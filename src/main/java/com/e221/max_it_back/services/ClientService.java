package com.e221.max_it_back.services;

import com.e221.max_it_back.dto.CitoyenDTO;
import com.e221.max_it_back.dto.ClientDTO;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.handler.HttpErrorHandlerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final WebClient.Builder webClientBuilder;
    private final JournalService journalService;

    @Value("${app.client.url}")
    private String clientUrl;

    public ClientDTO getClientByNumero(String numero) {
        String url=clientUrl + "/clients/{numero}";

        try {
            ClientDTO response = webClientBuilder.build()
                    .get()
                    .uri(url, numero)
                    .retrieve()
                    .onStatus(
                            status -> status.is4xxClientError() || status.is5xxServerError(),
                            clientResponse -> HttpErrorHandlerService.handleError(
                                    clientResponse,
                                    "gestion-client-back",
                                    url,
                                    "GET",
                                    null,
                                    journalService
                            )
                    )

                    .bodyToMono(ClientDTO.class)
                    .doOnSuccess(res -> journalService.log(
                            "gestion-client-back", url, "GET", 200, "Succès", null
                    ))
                    .block();

            return response;

        } catch (Exception e) {
            journalService.log(
                    "gestion-client-back", url, "GET", 500, e.getMessage(), null
            );
            throw new RuntimeException("Erreur lors de l’appel à app-senelec", e);
        }
    }
}

