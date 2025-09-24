package com.e221.max_it_back.rest.controller;

import com.e221.max_it_back.dto.request.CompteRequestDto;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.services.ClientService;
import com.e221.max_it_back.services.CompteService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/comptes")
@RequiredArgsConstructor
public class CompteController{

    private final CompteService compteService;

    @GetMapping("/{id}")
    public ResponseEntity<Compte> getById(@PathVariable Long id) {
        return ResponseEntity.ok(compteService.getById(id));
    }

    @GetMapping("/{nci}")
    public ResponseEntity<Compte> getByNci(@PathVariable String nci) {
        return ResponseEntity.ok(compteService.getByNci(nci));
    }
    @GetMapping("/{telephone}")
    public Optional<Compte> getByTelephone(@PathVariable String telephone) {
        return compteService.getByTelephone(telephone);
    }

    @PostMapping
    public Compte create(@RequestBody CompteRequestDto compte) {
        return  compteService.save(compte);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        compteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Compte>> getAll() {
        return ResponseEntity.ok(compteService.getAll());
    }
}
