package com.e221.max_it_back.repositories;

import com.e221.max_it_back.entities.Journal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JournalRepository extends JpaRepository<Journal, Long> {
    List<Journal> findByCompte_Id(Long compteId);

}

