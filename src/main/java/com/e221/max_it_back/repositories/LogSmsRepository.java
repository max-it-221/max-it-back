package com.e221.max_it_back.repositories;

import com.e221.max_it_back.entities.LogSms;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// Repository pour les logs SMS
public interface LogSmsRepository extends JpaRepository<LogSms, Long> {
    List<LogSms> findByNumeroTelephoneOrderByDateEnvoiDesc(String numeroTelephone);
    List<LogSms> findBySuccesOrderByDateEnvoiDesc(Boolean succes);
}