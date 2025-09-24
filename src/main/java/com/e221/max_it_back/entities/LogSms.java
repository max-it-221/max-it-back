package com.e221.max_it_back.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "log_sms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class LogSms {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_telephone", nullable = false)
    private String numeroTelephone;

    @Column(name = "message", columnDefinition = "TEXT")
    private String message;

    @Column(name = "succes")
    private Boolean succes;

    @Column(name = "details")
    private String details;

    @Column(name = "date_envoi")
    private LocalDateTime dateEnvoi;
}

