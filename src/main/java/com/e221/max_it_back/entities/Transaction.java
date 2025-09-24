package com.e221.max_it_back.entities;

import com.e221.max_it_back.entities.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue
    private Long id;
    private TransactionType description;
    @ManyToOne
    @JoinColumn(name = "compte_id")
    private Compte compte;
}
