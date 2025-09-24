package com.e221.max_it_back.services.serviceImpl;

// Interface du service SMS
public interface SmsService {
    void envoyerSMS(String numeroTelephone, String message);
    void envoyerCodeAuthentification(String numeroTelephone, String code);
}
