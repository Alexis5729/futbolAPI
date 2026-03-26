package cl.duoc.futbolapi.futbol_api.repository;

import cl.duoc.futbolapi.futbol_api.model.Player;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PlayerRepository {

    private final List<Player> playerList = new ArrayList<>();

    public List<Player> findAll(){
        return playerList;
    }

    public Optional<Player> findById(Integer id){
        return playerList.stream()
                .filter(player -> player.getId().equals(id))
                .findFirst();
    }

    public List<Player> findByIdTeam(Integer id){
        return playerList.stream()
                .filter(player -> player.getIdTeam().equals(id))
                .collect(Collectors.toList());
    }

    public List<Player> findByDorsal(Integer dorsal){
        return playerList.stream()
                .filter(player -> player.getDorsal().equals(dorsal))
                .collect(Collectors.toList());
    }

    public Player save(Player player){
        playerList.add(player);
        return player;
    }
}
