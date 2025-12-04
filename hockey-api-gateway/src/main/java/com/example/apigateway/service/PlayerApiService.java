/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.apigateway.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@Service
public class PlayerApiService {
    private final WebClient webClient;

    public PlayerApiService(@Value("${hockey.service.url:http://localhost:8080}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Flux<Object> getAllPlayers() {
        return webClient.get()
                .uri("/players")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Mono<Object> getPlayerById(String id) {
        return webClient.get()
                .uri("/players/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Flux<Object> getPlayersByTeamId(String teamId) {
        return webClient.get()
                .uri("/players/teams/{teamId}", teamId)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Mono<Object> createPlayer(Map<String, Object> player) {
        return webClient.post()
                .uri("/players")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(player)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Mono<Object> updatePlayer(String id, Map<String, Object> player) {
        return webClient.put()
                .uri("/players/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(player)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Mono<Void> deletePlayer(String id) {
        return webClient.delete()
                .uri("/players/{id}", id)
                .retrieve()
                .bodyToMono(Void.class);
    }
}

