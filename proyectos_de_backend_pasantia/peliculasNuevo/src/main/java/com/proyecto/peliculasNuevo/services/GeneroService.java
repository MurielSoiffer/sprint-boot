package com.proyecto.peliculasNuevo.services;

import com.proyecto.peliculasNuevo.entities.Genero;
import com.proyecto.peliculasNuevo.repositories.IGeneroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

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
}