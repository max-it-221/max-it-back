package com.e221.max_it_back.services;
import com.e221.max_it_back.dto.AchatDTO;
import com.e221.max_it_back.dto.request.AchatRequestDTO;
import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.handler.HttpErrorHandlerService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class AchatService {

    private final WebClient.Builder webClientBuilder;
    private final JournalService journalService;

   @Value("${app.senelec.url}")
    private String senelecUrl;

    public AchatDTO effectuerAchat(AchatRequestDTO request, Compte compte) {
        String url = senelecUrl + "/achats";

        try {
            AchatDTO response = webClientBuilder.build()
                    .post()
                    .uri(url)
                    .bodyValue(request)
                    .retrieve()
                    .onStatus(
                            status -> status.is4xxClientError() || status.is5xxServerError(),
                            clientResponse -> HttpErrorHandlerService.handleError(
                                    clientResponse,
                                    "app-senelec",
                                    url,
                                    "POST",
                                    compte,
                                    journalService
                            )
                    )

                    .bodyToMono(AchatDTO.class)
                    .doOnSuccess(res -> journalService.log(
                            "app-senelec", url, "POST", 200, "Succès", compte
                    ))
                    .block();

            return response;

        } catch (Exception e) {
            journalService.log(
                    "app-senelec", url, "POST", 500, e.getMessage(), compte
            );
            throw new RuntimeException("Erreur lors de l’appel à app-senelec", e);
        }
    }

}


