package com.e221.max_it_back.services;

import com.e221.max_it_back.dto.ClientDTO;
import com.e221.max_it_back.handler.HttpErrorHandlerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClientService {

    private final WebClient.Builder webClientBuilder;
    private final JournalService journalService;
    @Value("${app.client.url}")
    private String clientUrl;

    public Optional<ClientDTO> getClientByNumero(String numero) {
        String url=clientUrl + "/clients/{numero}";


            Optional<ClientDTO> response = Optional.ofNullable(webClientBuilder.build()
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
                    .block());
            return response;

        }
    }



