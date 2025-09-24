package com.e221.max_it_back.handler;



import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

// Classe pour la réponse d'erreur
@Data
@AllArgsConstructor
public class ErrorResponse {
    private String code;
    private String message;
    private int status;
    private LocalDateTime timestamp;
}
