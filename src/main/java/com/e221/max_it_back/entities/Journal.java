package com.e221.max_it_back.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class Journal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String service; // ex: "app-senelec"
    private String url;     // URL de la requête
    private String methode; // GET / POST / etc.
    private int status;
    @Column(columnDefinition = "TEXT")// 200 / 404 / 500...
    private String message; // résumé ou erreur
    private LocalDateTime date = LocalDateTime.now();

    @ManyToOne
    @JoinColumn(name = "compte_id",nullable = true)
    private Compte compte;
}
