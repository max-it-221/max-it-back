package com.e221.max_it_back.dto.request;

import com.e221.max_it_back.entities.enums.TransactionType;
import lombok.Data;

@Data
public class TransactionRequestDto {
    private String numeroCompte;
    private double montant;
    private TransactionType typeDeTransaction;
}
