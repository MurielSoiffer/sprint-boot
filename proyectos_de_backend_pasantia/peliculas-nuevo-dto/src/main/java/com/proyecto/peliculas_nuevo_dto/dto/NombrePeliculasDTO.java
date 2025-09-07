package com.proyecto.peliculas_nuevo_dto.dto;

public class NombrePeliculasDTO {
    String nombre;

    public NombrePeliculasDTO() {
    }
    public NombrePeliculasDTO(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
