/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.apigateway.controller;

import com.example.apigateway.service.TeamApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/teams")
public class TeamApiController {
    @Autowired
    private TeamApiService teamApiService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public Flux<Object> getAllTeams() {
        return teamApiService.getAllTeams();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<Object>> getTeamById(@PathVariable String id) {
        return teamApiService.getTeamById(id)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Object> createTeam(@RequestBody Map<String, Object> team) {
        return teamApiService.createTeam(team);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Mono<ResponseEntity<Object>> updateTeam(@PathVariable String id, @RequestBody Map<String, Object> team) {
        return teamApiService.updateTeam(id, team)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }

    @DeleteMapping(value = "/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteTeam(@PathVariable String id) {
        return teamApiService.deleteTeam(id);
    }
}

