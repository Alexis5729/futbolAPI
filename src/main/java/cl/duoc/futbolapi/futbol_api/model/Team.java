package cl.duoc.futbolapi.futbol_api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Team {

    @NotNull(message = "El id del equipo es obligatorio")
    private Integer id;

    @NotBlank(message = "El nombre del equipo es obligatorio")
    private String name;

    @NotNull(message = "El id del estadio es obligatorio")
    private Integer idStadium;

    public Team() {
    }

    public Team(Integer id, String name, Integer idStadium) {
        this.id = id;
        this.name = name;
        this.idStadium = idStadium;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getIdStadium() {
        return idStadium;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIdStadium(Integer idStadium) {
        this.idStadium = idStadium;
    }
}
