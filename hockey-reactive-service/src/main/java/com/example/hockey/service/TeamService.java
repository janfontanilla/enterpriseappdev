/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.hockey.service;

import com.example.hockey.model.Team;
import com.example.hockey.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class TeamService {
    @Autowired
    private TeamRepository teamRepository;

    public Flux<Team> findAll() {
        return teamRepository.findAll();
    }

    public Mono<Team> findById(String id) {
        return teamRepository.findById(id);
    }

    public Mono<Team> save(Team team) {
        return teamRepository.save(team);
    }

    public Mono<Team> update(String id, Team team) {
        return teamRepository.findById(id)
                .flatMap(existingTeam -> {
                    existingTeam.setTeamName(team.getTeamName());
                    existingTeam.setCity(team.getCity());
                    existingTeam.setFounded(team.getFounded());
                    existingTeam.setCoachName(team.getCoachName());
                    return teamRepository.save(existingTeam);
                });
    }

    public Mono<Void> delete(String id) {
        return teamRepository.deleteById(id);
    }

    public Mono<Boolean> existsById(String id) {
        return teamRepository.existsById(id);
    }
}

