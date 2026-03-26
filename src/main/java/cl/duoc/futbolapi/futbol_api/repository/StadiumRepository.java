package cl.duoc.futbolapi.futbol_api.repository;

import cl.duoc.futbolapi.futbol_api.model.Stadium;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StadiumRepository {

    private final List<Stadium> stadiumList = new ArrayList<>();

    public List<Stadium> findAll(){
        return stadiumList;
    }

    public Optional<Stadium> findById(Integer id){
        return stadiumList.stream()
                .filter(stadium -> stadium.getId().equals(id))
                .findFirst();

    }

    public Stadium save(Stadium stadium){
        stadiumList.add(stadium);
        return stadium;
    }
}
