package com.e221.max_it_back.rest.controller;

import com.e221.max_it_back.entities.Journal;
import com.e221.max_it_back.repositories.JournalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/journaux")
@RequiredArgsConstructor
public class JournalController {

    private final JournalRepository journalRepository;

    @GetMapping
    public List<Journal> getAll() {
        return journalRepository.findAll(Sort.by(Sort.Direction.DESC, "date"));
    }
    @GetMapping("/compte/{id}")
    public List<Journal> getJournauxByCompte(@PathVariable Long id) {
        return journalRepository.findByCompte_Id(id);
    }

}
