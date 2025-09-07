package com.proyecto.peliculas_nuevo_dto.services;

import com.proyecto.peliculas_nuevo_dto.dto.IdiomaDTO;
import com.proyecto.peliculas_nuevo_dto.dto.NombrePeliculasDTO;
import com.proyecto.peliculas_nuevo_dto.entities.Idioma;
import com.proyecto.peliculas_nuevo_dto.repositories.IIdiomaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class IdiomaService {

    @Autowired
    private IIdiomaRepository idiomaRepository;

    public Idioma save(Idioma idioma) {
        return idiomaRepository.save(idioma);
    }

    public List<Idioma> getAll() {
        return idiomaRepository.findAll();
    }

    public Optional<Idioma> getById(Long id) {
        return idiomaRepository.findById(id);
    }

    public void deleteById(Long id) {
        idiomaRepository.deleteById(id);
    }
    @Transactional
    public List<IdiomaDTO> findBy(){
        List<Idioma> idiomas = idiomaRepository.findAll();

        return idiomas.stream()
                .map(this::mapearConNombrePelicula)
                .collect(Collectors.toList());
    }

    public IdiomaDTO mapearConNombrePelicula(Idioma idioma){
        List<NombrePeliculasDTO> peliculasDTO = idioma.getPeliculas().stream()
                .map(pelicula -> new NombrePeliculasDTO(pelicula.getNombre()))
                .toList();
        return new IdiomaDTO(idioma.getId(),idioma.getNombre(),peliculasDTO);
    }
}
