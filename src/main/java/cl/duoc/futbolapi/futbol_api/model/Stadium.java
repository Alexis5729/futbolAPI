package cl.duoc.futbolapi.futbol_api.model;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class Stadium {

    @NotNull(message = "El id del estadio es obligatorio")
    private Integer id;

    @NotBlank(message = "El nombre del estadio es obligatorio")
    private String name;

    @NotBlank(message = "La ciudad del estadio es obligatoria")
    private String city;

    public Stadium() {
    }

    public Stadium(Integer id, String name, String city) {
        this.id = id;
        this.name = name;
        this.city = city;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
