package com.e221.max_it_back.services;

import com.e221.max_it_back.dto.CitoyenDTO;
import com.e221.max_it_back.dto.ClientDTO;
import com.e221.max_it_back.dto.request.CompteRequestDto;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.repositories.CompteRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CompteService {
    private final CompteRepository compteRepository;
    private final ClientService clientService;
    private final CitoyenService citoyenService;

    public Compte getById(Long id) {
        return compteRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Compte non trouvé avec l'id " + id));
    }

    public Compte getByNci(String nci) {
        return compteRepository.findByNci(nci);
    }
    public Compte getByTelephone(String telephone) {
        return compteRepository.findByTelephone(telephone);
    }
    public List<Compte> getAll() {
        return compteRepository.findAll();
    }

    public Compte save(CompteRequestDto compteDto) {
        CitoyenDTO citoyenDTO = citoyenService.getCitoyenByNci(compteDto.getNci()).orElseThrow(()->new EntityNotFoundException("Citoyen avec le NCI " + compteDto.getNci() + " non trouvé") );
        if (citoyenDTO==null) return null;
        ClientDTO clientDTO=clientService.getClientByNumero(compteDto.getNumero());
        if (clientDTO==null) return null;
        Compte compte = new Compte();
        compte.setNci(compteDto.getNci());
        compte.setTelephone(compteDto.getNumero());
        compte.setDateOuverture(LocalDate.now());
        compte.setPrenom(citoyenDTO.getPrenom());
        compte.setNom(citoyenDTO.getNom());

        return compteRepository.save(compte);
    }


    public void delete(Long id) {
        if (!compteRepository.existsById(id)) {
            throw new EntityNotFoundException("Compte non trouvé avec l'id " + id);
        }
        compteRepository.deleteById(id);
    }
}
