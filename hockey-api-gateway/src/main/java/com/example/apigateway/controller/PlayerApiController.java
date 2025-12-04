/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.apigateway.controller;

import com.example.apigateway.service.PlayerApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class PlayerApiController {
    @Autowired
    private PlayerApiService playerApiService;

    @GetMapping(value = "/teams/{teamId}/players", produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<Object> getPlayersByTeamId(@PathVariable String teamId) {
        return playerApiService.getPlayersByTeamId(teamId);
    }

    @GetMapping(value = "/players", produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<Object> getAllPlayers() {
        return playerApiService.getAllPlayers();
    }

    @GetMapping(value = "/players/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<Object>> getPlayerById(@PathVariable String id) {
        return playerApiService.getPlayerById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping(value = "/players", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Object> createPlayer(@RequestBody Map<String, Object> player) {
        return playerApiService.createPlayer(player);
    }

    @PutMapping(value = "/players/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<Object>> updatePlayer(@PathVariable String id, @RequestBody Map<String, Object> player) {
        return playerApiService.updatePlayer(id, player)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping(value = "/players/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deletePlayer(@PathVariable String id) {
        return playerApiService.deletePlayer(id);
    }
}

