package com.e221.max_it_back.rest.controller;

import com.e221.max_it_back.dto.request.CompteRequestDto;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.services.CompteService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    public ResponseEntity<Compte> getByTelephone(@PathVariable String telephone) {
        return ResponseEntity.ok(compteService.getByTelephone(telephone));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody CompteRequestDto compte) {
        try {
            Compte compt = compteService.save(compte);
            return ResponseEntity.status(HttpStatus.CREATED).body(compt);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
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
