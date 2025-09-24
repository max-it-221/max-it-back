package com.e221.max_it_back.services;

import com.e221.max_it_back.dto.CitoyenDTO;
import com.e221.max_it_back.dto.ClientDTO;
import com.e221.max_it_back.dto.request.CompteRequestDto;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.entities.enums.StatutCompte;
import com.e221.max_it_back.entities.enums.TypeCompte;
import com.e221.max_it_back.handler.CitoyenNotFoundException;
import com.e221.max_it_back.handler.CompteCreationException;
import com.e221.max_it_back.handler.IncoherenceDataException;
import com.e221.max_it_back.repositories.CompteRepository;
import com.e221.max_it_back.services.serviceImpl.SmsService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Slf4j
@Service
@RequiredArgsConstructor
public class CompteService {
    private final CompteRepository compteRepository;
    private final ClientService clientService;
    private final CitoyenService citoyenService;
    @Autowired
    private SmsService smsService;
    private String encoderCode(String codeEnClair) {
        return BCrypt.hashpw(codeEnClair, BCrypt.gensalt());
    }

    private boolean verifierCode(String codeEnClair, String codeEncode) {
        return BCrypt.checkpw(codeEnClair, codeEncode);
    }
    public Compte getById(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Compte non trouvé avec l'id " + id));
    }

    public Compte getByNci(String nci) {
        return compteRepository.findByNci(nci);
    }
    public Optional<Compte> getByTelephone(String telephone) {
        return compteRepository.findByTelephone(telephone);
    }
    public List<Compte> getAll() {
        return compteRepository.findAll();
    }


    public Compte save(CompteRequestDto compteDto) {
        // 1. Vérification de l'existence du compte
        Optional<Compte> compteExistant = compteRepository.findByTelephone(compteDto.getNumero());
        if (compteExistant.isPresent()) {
            throw new CompteAlreadyExistsException("Ce numéro admet déjà un compte");
        }

        Optional<CitoyenDTO> citoyenDTO = Optional.empty();
        Optional<ClientDTO> clientDTO = Optional.empty();

        boolean citoyenVerifie = false;
        boolean clientVerifie = false;

        // 2. Vérification du citoyen via AppDAF
        try {
            citoyenDTO = citoyenService.getCitoyenByNci(compteDto.getNci());
            citoyenVerifie = citoyenDTO.isPresent();

            if (citoyenVerifie) {
                log.info("Citoyen vérifié avec succès pour NCI: {}", compteDto.getNci());
            }
        } catch (Exception e) {
            log.error("Erreur lors de la vérification du citoyen avec NCI {}: {}",
                    compteDto.getNci(), e.getMessage());
        }

        // 3. Vérification du client via GesClient
        try {
            clientDTO = clientService.getClientByNumero(compteDto.getNumero());
            clientVerifie = clientDTO.isPresent();

            if (clientVerifie) {
                log.info("Client vérifié avec succès pour numéro: {}", compteDto.getNumero());
            }
        } catch (Exception e) {
            log.error("Erreur lors de la vérification du client avec numéro {}: {}",
                    compteDto.getNumero(), e.getMessage());
        }

        // 4. Validation des vérifications croisées
        if (!citoyenVerifie) {
            throw new CitoyenNotFoundException("Citoyen introuvable avec le NCI " + compteDto.getNci());
        }

        if (!clientVerifie) {
            throw new com.e221.max_it_back.handler.ClientNotFoundException("Client introuvable avec le numéro " + compteDto.getNumero());
        }

        // 5. Vérification de cohérence des données (optionnel mais recommandé)
        if (!verifierCoherenceDonnees(citoyenDTO.get(), clientDTO.get(), compteDto)) {
            throw new IncoherenceDataException("Incohérence détectée entre les données du citoyen et du client");
        }

        // 6. Création du compte
        try {
            Compte compte = new Compte();
            compte.setNci(compteDto.getNci());
            compte.setTelephone(compteDto.getNumero());
            compte.setDateOuverture(LocalDate.now());
            compte.setPrenom(citoyenDTO.get().getPrenom());
            compte.setNom(citoyenDTO.get().getNom());
            compte.setAdresse(compteDto.getAdresse()); // Ajout de l'adresse
            compte.setSolde(BigDecimal.ZERO); // Solde initial
            compte.setStatut(StatutCompte.ACTIF); // Statut initial
            compte.setTypeCompte(TypeCompte.PRINCIPAL); // Type de compte

            // Génération du code d'authentification initial
            String codeAuth = genererCodeAuthentification();
            compte.setCodeAuthentification(encoderCode(codeAuth));
            compte.setPremierConnexion(true);

            Compte compteCree = compteRepository.save(compte);

            // 8. Envoi du code d'authentification par SMS
            try {
                envoyerCodeAuthentification(compte.getTelephone(), codeAuth);
                log.info("Code d'authentification envoyé pour le compte: {}", compte.getId());
            } catch (Exception e) {
                log.error("Erreur lors de l'envoi du code d'authentification: {}", e.getMessage());
                // Le compte est créé mais l'envoi du SMS a échoué
                // Vous pourriez vouloir implémenter une logique de retry ou alerter l'administrateur
            }

            return compteCree;

        } catch (Exception e) {
            log.error("Erreur lors de la création du compte: {}", e.getMessage());
            throw new CompteCreationException("Erreur lors de la création du compte", e);
        }
    }

    // Méthode auxiliaire pour vérifier la cohérence des données
    private boolean verifierCoherenceDonnees(CitoyenDTO citoyen, ClientDTO client, CompteRequestDto compteDto) {
        // Vérifications de cohérence entre les données
        // Par exemple: nom/prénom cohérents, numéros valides, etc.

        if (!citoyen.getPrenom().equalsIgnoreCase(compteDto.getPrenom()) ||
                !citoyen.getNom().equalsIgnoreCase(compteDto.getNom())) {
            return false;
        }

        // Autres vérifications selon vos règles métier
        return true;
    }



    // Méthode auxiliaire pour générer un code d'authentification
    private String genererCodeAuthentification() {
        return String.format("%06d", new Random().nextInt(1000000));
    }

    // Méthode auxiliaire pour envoyer le code par SMS
    private void envoyerCodeAuthentification(String telephone, String code) {
        String message = String.format("Votre code d'authentification Maxit: %s", code);
        smsService.envoyerSMS(telephone, message);
    }
    public void delete(Long id) {
        if (!compteRepository.existsById(id)) {
            throw new EntityNotFoundException("Compte non trouvé avec l'id " + id);
        }
        compteRepository.deleteById(id);
    }

    public static class CompteAlreadyExistsException extends RuntimeException {
        public CompteAlreadyExistsException(String message) {
            super(message);
        }
    }

}

