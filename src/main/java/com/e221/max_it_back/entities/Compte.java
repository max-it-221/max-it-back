package com.e221.max_it_back.entities;

import com.e221.max_it_back.entities.enums.StatutCompte;
import com.e221.max_it_back.entities.enums.TypeCompte;
import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Entity
@Data
public class Compte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dateOuverture;
    private String telephone;
    private String nci;
    private String nom;
    private String prenom;
private String adresse;
private StatutCompte statut;
private BigDecimal solde;
private TypeCompte typeCompte;
    private boolean  premierConnexion;
    private String codeAuthentification;
    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private List<Transaction> transactions;

    @OneToMany(mappedBy = "compte", cascade = CascadeType.ALL)
    private List<Image> images;

}
