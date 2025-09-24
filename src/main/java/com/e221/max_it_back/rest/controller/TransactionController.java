package com.e221.max_it_back.rest.controller;

import com.e221.max_it_back.dto.AchatDTO;
import com.e221.max_it_back.dto.CitoyenDTO;
import com.e221.max_it_back.dto.ClientDTO;
import com.e221.max_it_back.dto.request.AchatRequestDTO;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.services.AchatService;
import com.e221.max_it_back.services.CitoyenService;
import com.e221.max_it_back.services.ClientService;
import com.e221.max_it_back.services.CompteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {
    private final CitoyenService citoyenService;
    private final ClientService clientService;
    private final AchatService achatService;
    private final CompteService compteService;

    @GetMapping("/citoyen/{nci}")
    public Optional<CitoyenDTO> getCitoyen(@PathVariable String nci) {
        return citoyenService.getCitoyenByNci(nci);
    }

    @GetMapping("/client/{numero}")
    public Optional<ClientDTO> getClient(@PathVariable String numero) {
        return clientService.getClientByNumero(numero);
    }

    @PostMapping("/achat/{compteId}")
    public ResponseEntity<AchatDTO> effectuerAchat(
            @PathVariable Long compteId,
            @RequestBody AchatRequestDTO request
    ) {
        Compte compte = compteService.getById(compteId); // ou findById
        AchatDTO achat = achatService.effectuerAchat(request, compte);
        return ResponseEntity.ok(achat);
    }

}
