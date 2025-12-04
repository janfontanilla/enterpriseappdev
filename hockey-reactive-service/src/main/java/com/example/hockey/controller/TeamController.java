/*
Student Name: Jan Fontanilla
Student Number: 301380907
Submission Date: Dec 3, 2025
*/

package com.example.hockey.controller;

import com.example.hockey.model.Team;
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
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    private TeamService teamService;

    @GetMapping(produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> listTeams(Model model) {
        model.addAttribute("teams", teamService.findAll().collectList().block());
        return Mono.just("teams/list");
    }

    @GetMapping(value = "/{id}", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> getTeam(@PathVariable String id, Model model) {
        Team team = teamService.findById(id).block();
        if (team == null) {
            return Mono.just("redirect:/teams");
        }
        model.addAttribute("team", team);
        return Mono.just("teams/edit");
    }

    @GetMapping(value = "/add", produces = MediaType.TEXT_HTML_VALUE)
    public Mono<String> showAddForm(Model model) {
        model.addAttribute("team", new Team());
        return Mono.just("teams/add");
    }

    @PostMapping(consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Mono<String> createTeam(@Valid @ModelAttribute Team team, BindingResult result, Model model) {
        if (result.hasErrors()) {
            return Mono.just("teams/add");
        }
        return teamService.save(team)
                .then(Mono.just("redirect:/teams"));
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_FORM_URLENCODED_VALUE)
    public Mono<String> updateTeam(@PathVariable String id, @Valid @ModelAttribute Team team, BindingResult result) {
        if (result.hasErrors()) {
            return Mono.just("teams/edit");
        }
        return teamService.update(id, team)
                .then(Mono.just("redirect:/teams"));
    }

    @DeleteMapping(value = "/{id}", consumes = MediaType.ALL_VALUE)
    public Mono<String> deleteTeam(@PathVariable String id) {
        return teamService.delete(id)
                .then(Mono.just("redirect:/teams"));
    }

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Flux<Team> getAllTeamsJson() {
        return teamService.findAll();
    }

    @GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Mono<Team> getTeamJson(@PathVariable String id) {
        return teamService.findById(id);
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<Team> createTeamJson(@Valid @RequestBody Team team) {
        return teamService.save(team);
    }

    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    public Mono<Team> updateTeamJson(@PathVariable String id, @Valid @RequestBody Team team) {
        return teamService.update(id, team);
    }

    @DeleteMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseBody
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public Mono<Void> deleteTeamJson(@PathVariable String id) {
        return teamService.delete(id);
    }
}

