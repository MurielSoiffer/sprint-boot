package com.proyecto.peliculas_nuevo_dto.dto;

import com.proyecto.peliculas_nuevo_dto.entities.Genero;

import java.util.List;

public class PeliculaDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Integer duracion;
    private String genero;
    private List<NombreIdiomaDTO> idiomas;

    public PeliculaDTO() {
    }

    public PeliculaDTO(Long id, String nombre, String descripcion, Integer duracion, String genero, List<NombreIdiomaDTO> idiomas) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.duracion = duracion;
        this.genero = genero;
        this.idiomas = idiomas;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getDuracion() {
        return duracion;
    }

    public void setDuracion(Integer duracion) {
        this.duracion = duracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public List<NombreIdiomaDTO> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<NombreIdiomaDTO> idiomas) {
        this.idiomas = idiomas;
    }
}
