package com.proyecto.peliculas_nuevo_dto.dto;

import java.util.List;

public class IdiomaDTO {


    private Long id;
    private String nombre;
    private List<NombrePeliculasDTO> peliculas;

    public IdiomaDTO() {
    }

    public IdiomaDTO(Long id,String nombre, List<NombrePeliculasDTO> peliculas) {
        this.id = id;
        this.nombre = nombre;
        this.peliculas = peliculas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<NombrePeliculasDTO> getPeliculas() {
        return peliculas;
    }

    public void setPeliculas(List<NombrePeliculasDTO> peliculas) {
        this.peliculas = peliculas;
    }
}
