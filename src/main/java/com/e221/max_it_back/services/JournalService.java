package com.e221.max_it_back.services;

import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.entities.Journal;
import com.e221.max_it_back.repositories.JournalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class JournalService {

    private final JournalRepository journalRepository;

    public void log(String service, String url, String methode, int status, String message, Compte compte) {
        Journal journal = new Journal();
        journal.setService(service);
        journal.setUrl(url);
        journal.setMethode(methode);
        journal.setStatus(status);
        journal.setMessage(message);
        journal.setDate(LocalDateTime.now());
        journal.setCompte(compte);
        journalRepository.save(journal);
    }

}

