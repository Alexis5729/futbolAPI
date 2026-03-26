package cl.duoc.futbolapi.futbol_api.service;

import cl.duoc.futbolapi.futbol_api.model.Stadium;
import cl.duoc.futbolapi.futbol_api.repository.StadiumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StadiumService {

    private final StadiumRepository stadiumRepository;

    public StadiumService(StadiumRepository stadiumRepository){
        this.stadiumRepository = stadiumRepository;
    }

    public List<Stadium> getAll(){
        return stadiumRepository.findAll();
    }

    public Stadium create(Stadium stadium){
        if (stadiumRepository.findById(stadium.getId()).isPresent()){
            throw new IllegalArgumentException("Ya existe un estadio con ese id");
        }
        return stadiumRepository.save(stadium);
    }

    public boolean existsById(Integer id){
        return stadiumRepository.findById(id).isPresent();
    }
}
