package com.proyecto.peliculas_nuevo_dto.services;

import com.proyecto.peliculas_nuevo_dto.dto.GeneroDTO;
import com.proyecto.peliculas_nuevo_dto.dto.IdiomaDTO;
import com.proyecto.peliculas_nuevo_dto.dto.NombrePeliculasDTO;
import com.proyecto.peliculas_nuevo_dto.entities.Genero;
import com.proyecto.peliculas_nuevo_dto.entities.Idioma;
import com.proyecto.peliculas_nuevo_dto.repositories.IGeneroRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GeneroService {

    @Autowired
    private IGeneroRepository generoRepository;

    public List<Genero> getAll() {
        return generoRepository.findAll();
    }

    public Optional<Genero> getById(Long id) {
        return generoRepository.findById(id);
    }

    public Genero save(Genero genero) {
        return generoRepository.save(genero);
    }
    @Transactional
    public List<GeneroDTO> findBy(){
        List<Genero> generos = generoRepository.findAll();

        return generos.stream()
                .map(this::mapearConNombrePelicula)
                .collect(Collectors.toList());
    }

    public GeneroDTO mapearConNombrePelicula(Genero genero){
        List<NombrePeliculasDTO> peliculasDTO = genero.getPeliculas().stream()
                .map(pelicula -> new NombrePeliculasDTO(pelicula.getNombre()))
                .toList();
        return new GeneroDTO(genero.getId(),genero.getNombre(),peliculasDTO);
    }
}
