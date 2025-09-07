package com.proyecto.peliculasNuevo.services;

import com.proyecto.peliculasNuevo.entities.Pelicula;
import com.proyecto.peliculasNuevo.entities.Genero;
import com.proyecto.peliculasNuevo.entities.Idioma;
import com.proyecto.peliculasNuevo.repositories.IPeliculaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PeliculaService {

    @Autowired
    IPeliculaRepository peliculaRepository;

    @Autowired
    GeneroService generoService;

    @Autowired
    IdiomaService idiomaService;

    public Pelicula save(Pelicula pelicula) {
        if (pelicula.getGenero() != null && pelicula.getGenero().getId() != null) {
            Optional<Genero> genero = generoService.getById(pelicula.getGenero().getId());
            if(genero.isEmpty()){
                //.orElseThrow(() -> new RuntimeException("Género no encontrado"));
            }

            pelicula.setGenero(genero.get());
        }

        if (pelicula.getIdiomas() != null) {
            pelicula.setIdiomas(pelicula.getIdiomas().stream()
                    .map(idioma -> idiomaService.getById(idioma.getId())
                            .orElseThrow(() -> new RuntimeException("Idioma no encontrado")))
                    .collect(Collectors.toList()));
        }

        return peliculaRepository.save(pelicula);
    }

    @Transactional
    public Pelicula updateById(Pelicula request, Long id) {
        Optional<Pelicula>  peliculaExistente = peliculaRepository.findById(id);
        if(peliculaExistente.isEmpty()) {
            // .orElseThrow(() -> new RuntimeException("Pelicula no encontrada"));
        }

        peliculaExistente.get().setNombre(request.getNombre());
        peliculaExistente.get().setDescripcion(request.getDescripcion());
        peliculaExistente.get().setDuracion(request.getDuracion());

        return peliculaRepository.save(peliculaExistente.get());
    }

    public List<Pelicula> getAll(){
        return peliculaRepository.findAll();
    }

    public Optional<Pelicula> getById(Long id){
        return peliculaRepository.findById(id);
    }

    public void deleteById(Long id){
        peliculaRepository.deleteById(id);
    }
}