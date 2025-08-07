package com.e221.max_it_back.repositories;

import com.e221.max_it_back.entities.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CompteRepository extends JpaRepository<Compte,Long> {
    boolean existsByNci(String nci);
    Compte findByNci(String nci);
    Compte findByTelephone(String telephone);
}
