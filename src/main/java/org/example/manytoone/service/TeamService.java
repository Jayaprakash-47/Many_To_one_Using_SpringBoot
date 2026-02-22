package org.example.manytoone.service;

import org.example.manytoone.entity.Player;
import org.example.manytoone.entity.Team;
import org.example.manytoone.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {
    @Autowired
    private TeamRepository teamRepository;

    public Team add(Team team){
        List<Player> players=team.getPlayers();
        if(players!=null){

            players.forEach(player -> player.setTeam(team));

        }
        return teamRepository.save(team);
    }

    public List<Team> findAll(){
        return teamRepository.findAll();
    }

    public Team findById(Long id){
        return teamRepository.findById(id).orElse(null);
    }
    public boolean deleteById(Long id){
        if(id!=null){
            teamRepository.deleteById(id);
            return true;
        }
       return false;
    }
}
