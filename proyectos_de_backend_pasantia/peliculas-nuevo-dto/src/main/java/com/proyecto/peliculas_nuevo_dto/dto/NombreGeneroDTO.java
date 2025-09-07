package com.proyecto.peliculas_nuevo_dto.dto;

public class NombreGeneroDTO {

    String nombre;

    public NombreGeneroDTO() {
    }

    public NombreGeneroDTO(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
