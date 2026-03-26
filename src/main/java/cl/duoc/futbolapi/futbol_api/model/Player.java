package cl.duoc.futbolapi.futbol_api.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Player {

    @NotNull(message = "El id del jugador es obligatorio")
    private Integer id;

    @NotBlank(message = "El nombre del jugador es obligatorio")
    private String name;

    @NotNull(message = "El dorsal del jugador es obligatorio")
    private Integer dorsal;

    @NotNull(message = "El id del equipo es obligatorio")
    private Integer idTeam;

    public Player() {
    }

    public Player(Integer id, String name, Integer dorsal, Integer idTeam) {
        this.id = id;
        this.name = name;
        this.dorsal = dorsal;
        this.idTeam = idTeam;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Integer getDorsal() {
        return dorsal;
    }

    public Integer getIdTeam() {
        return idTeam;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDorsal(Integer dorsal) {
        this.dorsal = dorsal;
    }

    public void setIdTeam(Integer idTeam) {
        this.idTeam = idTeam;
    }
}
