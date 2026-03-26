package cl.duoc.futbolapi.futbol_api.repository;

import cl.duoc.futbolapi.futbol_api.model.Team;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class TeamRepository {

    private final List<Team> teamList = new ArrayList<>();

    public List<Team> findAll() {
        return teamList;
    }

    public Optional<Team> findById(Integer id){
        return teamList.stream()
                .filter(team -> team.getId().equals(id))
                .findFirst();
    }

    public List<Team> findByIdStadium(Integer idStadium){
        return teamList.stream()
                .filter(team -> team.getIdStadium().equals(idStadium))
                .collect(Collectors.toList());
    }

    public Team save(Team team){
        teamList.add(team);
        return team;
    }

    public List<Team> saveAll(List<Team> teams){
        teamList.addAll(teams);
        return teams;
    }
}
