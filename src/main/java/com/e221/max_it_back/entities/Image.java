package com.e221.max_it_back.entities;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Image {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String type;
    private String nom;

    @ManyToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;
}
