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
public class TeamApiService {
    private final WebClient webClient;

    public TeamApiService(@Value("${hockey.service.url:http://localhost:8080}") String baseUrl) {
        this.webClient = WebClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public Flux<Object> getAllTeams() {
        return webClient.get()
                .uri("/teams")
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToFlux(Object.class);
    }

    public Mono<Object> getTeamById(String id) {
        return webClient.get()
                .uri("/teams/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Mono<Object> createTeam(Map<String, Object> team) {
        return webClient.post()
                .uri("/teams")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(team)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Mono<Object> updateTeam(String id, Map<String, Object> team) {
        return webClient.put()
                .uri("/teams/{id}", id)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(team)
                .retrieve()
                .bodyToMono(Object.class);
    }

    public Mono<Void> deleteTeam(String id) {
        return webClient.delete()
                .uri("/teams/{id}", id)
                .retrieve()
                .bodyToMono(Void.class);
    }
}

