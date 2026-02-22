package org.example.manytoone.service;

import org.example.manytoone.entity.Player;
import org.example.manytoone.entity.Team;
import org.example.manytoone.repository.PlayerRepository;
import org.example.manytoone.repository.TeamRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {
    @Autowired
    private PlayerRepository playerRepository;
    @Autowired
    private TeamRepository teamRepository;

    public Player add(Player player){
        Team t=player.getTeam();
        if(t!=null){
            t=teamRepository.save(t);
           player.setTeam(t);
           return playerRepository.save(player);
        }
        return playerRepository.save(player);
    }

    public List<Player> findAll(){
        return playerRepository.findAll();
    }
    public Player findById(Long id){
        return playerRepository.findById(id).orElse(null);
    }

    public boolean deleteById(Long id){
        Player p=playerRepository.findById(id).orElse(null);
        if(p!=null){
            playerRepository.deleteById(id);
            return true;
        }
        return false;
    }

}
