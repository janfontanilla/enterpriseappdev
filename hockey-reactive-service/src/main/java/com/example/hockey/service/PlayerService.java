/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.hockey.service;

import com.example.hockey.model.Player;
import com.example.hockey.repository.PlayerRepository;
import com.example.hockey.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class PlayerService {
    @Autowired
    private PlayerRepository playerRepository;
    
    @Autowired
    private TeamRepository teamRepository;

    public Flux<Player> findAll() {
        return playerRepository.findAll();
    }

    public Mono<Player> findById(String id) {
        return playerRepository.findById(id);
    }

    public Flux<Player> findByTeamId(String teamId) {
        return playerRepository.findByTeamId(teamId);
    }

    public Mono<Player> save(Player player) {
        if (player.getTeamId() == null || player.getTeamId().isEmpty()) {
            return Mono.error(new IllegalArgumentException("Team ID is required"));
        }
        return teamRepository.existsById(player.getTeamId())
                .flatMap(exists -> {
                    if (!exists) {
                        return Mono.error(new IllegalArgumentException("Team does not exist"));
                    }
                    return playerRepository.save(player);
                });
    }

    public Mono<Player> update(String id, Player player) {
        return playerRepository.findById(id)
                .flatMap(existingPlayer -> {
                    if (player.getTeamId() != null && !player.getTeamId().isEmpty()) {
                        return teamRepository.existsById(player.getTeamId())
                                .flatMap(exists -> {
                                    if (!exists) {
                                        return Mono.error(new IllegalArgumentException("Team does not exist"));
                                    }
                                    existingPlayer.setFirstName(player.getFirstName());
                                    existingPlayer.setLastName(player.getLastName());
                                    existingPlayer.setPosition(player.getPosition());
                                    existingPlayer.setJerseyNumber(player.getJerseyNumber());
                                    existingPlayer.setAge(player.getAge());
                                    existingPlayer.setTeamId(player.getTeamId());
                                    return playerRepository.save(existingPlayer);
                                });
                    }
                    existingPlayer.setFirstName(player.getFirstName());
                    existingPlayer.setLastName(player.getLastName());
                    existingPlayer.setPosition(player.getPosition());
                    existingPlayer.setJerseyNumber(player.getJerseyNumber());
                    existingPlayer.setAge(player.getAge());
                    return playerRepository.save(existingPlayer);
                });
    }

    public Mono<Void> delete(String id) {
        return playerRepository.deleteById(id);
    }
}

