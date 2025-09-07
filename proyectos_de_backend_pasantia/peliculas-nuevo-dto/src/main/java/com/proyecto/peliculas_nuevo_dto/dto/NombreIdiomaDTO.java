package com.proyecto.peliculas_nuevo_dto.dto;

public class NombreIdiomaDTO {
    String nombre;
    public NombreIdiomaDTO() {
    }

    public NombreIdiomaDTO(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
