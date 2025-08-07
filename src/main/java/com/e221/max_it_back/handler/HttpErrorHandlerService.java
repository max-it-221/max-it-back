package com.e221.max_it_back.handler;

import com.e221.max_it_back.entities.Compte;
import com.e221.max_it_back.services.JournalService;
import org.springframework.web.reactive.function.client.ClientResponse;
import reactor.core.publisher.Mono;

public class HttpErrorHandlerService {
    public static Mono<? extends Throwable> handleError(
            ClientResponse clientResponse,
            String serviceName,
            String url,
            String method,
            Object payload,
            JournalService journalService
    ) {
        return clientResponse.bodyToMono(String.class)
                .map(errorBody -> {
                    try {
                        journalService.log(
                                serviceName,
                                url,
                                method,
                                clientResponse.statusCode().value(),
                                errorBody,
                                (Compte) payload
                        );
                    } catch (Exception e) {
                        // Ignorer les erreurs de log pour ne pas masquer l’erreur principale
                    }
                    return new RuntimeException("Erreur " + serviceName + " : " + errorBody);
                });
    }
}
