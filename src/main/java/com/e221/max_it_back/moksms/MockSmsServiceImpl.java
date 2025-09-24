package com.e221.max_it_back.moksms;


import com.e221.max_it_back.entities.LogSms;
import com.e221.max_it_back.repositories.LogSmsRepository;
import com.e221.max_it_back.services.serviceImpl.SmsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

// Configuration pour l'environnement de développement/test
@Service
@Profile("dev")
@Primary
@Slf4j
public class MockSmsServiceImpl implements SmsService {

    @Autowired
    private LogSmsRepository logSmsRepository;

    @Override
    public void envoyerSMS(String numeroTelephone, String message) {
        // Simulation d'envoi pour le développement
        log.info("=== SIMULATION SMS ===");
        log.info("Vers: {}", numeroTelephone);
        log.info("Message: {}", message);
        log.info("====================");

        // Simulation d'un délai d'envoi
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Journalisation
        LogSms logSms = new LogSms();
        logSms.setNumeroTelephone(numeroTelephone);
        logSms.setMessage(message);
        logSms.setSucces(true);
        logSms.setDetails("SMS simulé en environnement de développement");
        logSms.setDateEnvoi(LocalDateTime.now());

        logSmsRepository.save(logSms);
    }

    @Override
    public void envoyerCodeAuthentification(String numeroTelephone, String code) {
        String message = String.format("Votre code d'authentification Maxit: %s", code);
        envoyerSMS(numeroTelephone, message);
    }
}
