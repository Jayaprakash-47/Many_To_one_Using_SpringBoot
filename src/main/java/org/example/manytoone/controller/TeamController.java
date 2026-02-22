package org.example.manytoone.controller;

import org.example.manytoone.entity.Team;
import org.example.manytoone.service.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teams")
public class TeamController {
    @Autowired
    private TeamService teamService;

    @PostMapping
    public ResponseEntity<Team> addTeam(@RequestBody Team team){
        return ResponseEntity.ok(teamService.add(team));
    }

    @GetMapping
    public List<Team> getAll(){
        return teamService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Team> getById(@PathVariable Long id){
        Team team = teamService.findById(id);
        return team != null ? ResponseEntity.ok(team) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Long id){
        teamService.deleteById(id);
        return ResponseEntity.ok("Deleted Successfully");
    }
}
