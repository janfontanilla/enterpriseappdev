/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.hockey.controller;

import com.example.hockey.model.Player;
import com.example.hockey.model.Team;
import com.example.hockey.service.PlayerService;
import com.example.hockey.service.TeamService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/players")
public class PlayerController {
    @Autowired
    private PlayerService playerService;
    
    @Autowired
    private TeamService teamService;

    @GetMapping(produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> listPlayers(Model model) {
        model.addAttribute("players", playerService.findAll().collectList().block());
        model.addAttribute("teams", teamService.findAll().collectList().block());
        return Mono.just("players/list");
    }

    @GetMapping(value = "/{id}", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getPlayer(@PathVariable String id, Model model) {
        Player player = playerService.findById(id).block();
        if (player == null) {
            return Mono.just("redirect:/players");
        }
        model.addAttribute("player", player);
        model.addAttribute("teams", teamService.findAll().collectList().block());
        return Mono.just("players/edit");
    }

    @GetMapping(value = "/add", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> showAddForm(Model model) {
        model.addAttribute("player", new Player());
        model.addAttribute("teams", teamService.findAll().collectList().block());
        return Mono.just("players/add");
    }

    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Mono<String> createPlayer(@Valid @ModelAttribute Player player, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("teams", teamService.findAll().collectList().block());
            return Mono.just("players/add");
        }
        return playerService.save(player)
                .onErrorResume(e -> {
                    model.addAttribute("error", e.getMessage());
                    model.addAttribute("teams", teamService.findAll().collectList().block());
                    return Mono.just("players/add");
                })
                .then(Mono.just("redirect:/players"));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Mono<String> updatePlayer(@PathVariable String id, @Valid @ModelAttribute Player player, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("teams", teamService.findAll().collectList().block());
            return Mono.just("players/edit");
        }
        return playerService.update(id, player)
                .onErrorResume(e -> {
                    model.addAttribute("error", e.getMessage());
                    model.addAttribute("teams", teamService.findAll().collectList().block());
                    return Mono.just("players/edit");
                })
                .then(Mono.just("redirect:/players"));
    }

    @DeleteMapping(value = "/{id}", consumes = MediaType.ALL_VALUE)
    public Mono<String> deletePlayer(@PathVariable String id) {
        return playerService.delete(id)
                .then(Mono.just("redirect:/players"));
    }

    @GetMapping(value = "/teams/{teamId}", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getPlayersByTeam(@PathVariable String teamId, Model model) {
        model.addAttribute("players", playerService.findByTeamId(teamId).collectList().block());
        model.addAttribute("teamId", teamId);
        return Mono.just("players/list");
    }

    @GetMapping(value = "/teams/{teamId}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Flux<Player> getPlayersByTeamJson(@PathVariable String teamId) {
        return playerService.findByTeamId(teamId);
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Flux<Player> getAllPlayersJson() {
        return playerService.findAll();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Mono<Player> getPlayerJson(@PathVariable String id) {
        return playerService.findById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Player> createPlayerJson(@Valid @RequestBody Player player) {
        return playerService.save(player);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Mono<Player> updatePlayerJson(@PathVariable String id, @Valid @RequestBody Player player) {
        return playerService.update(id, player);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deletePlayerJson(@PathVariable String id) {
        return playerService.delete(id);
    }
}

