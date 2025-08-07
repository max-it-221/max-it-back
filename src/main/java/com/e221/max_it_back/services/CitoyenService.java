package com.e221.max_it_back.services;

import com.e221.max_it_back.dto.AchatDTO;
import com.e221.max_it_back.dto.CitoyenDTO;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.handler.HttpErrorHandlerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CitoyenService {

    private final WebClient.Builder webClientBuilder;
    private final JournalService journalService;

    @Value("${app.daf.url}")
    private String dafUrl;

    public Optional<CitoyenDTO> getCitoyenByNci(String nci) {
        String url =dafUrl + "/citoyens/{nci}";

            Optional<CitoyenDTO> response = Optional.ofNullable(webClientBuilder.build()
                    // ✅ remplacer .post() par .get()
                    .get()
                    .uri(dafUrl + "/citoyens/{nci}", nci)
                    .retrieve()
                    .onStatus(
                            status -> status.is4xxClientError() || status.is5xxServerError(),
                            clientResponse -> HttpErrorHandlerService.handleError(
                                    clientResponse,
                                    "app-daf",
                                    url,
                                    "GET",
                                    null,
                                    journalService
                            )
                    )
                    .bodyToMono(CitoyenDTO.class)
                    .doOnSuccess(res -> journalService.log(
                            "app-daf", url, "GET", 200, "Succès", null
                    ))
                    .block());

return response;

    }


}

