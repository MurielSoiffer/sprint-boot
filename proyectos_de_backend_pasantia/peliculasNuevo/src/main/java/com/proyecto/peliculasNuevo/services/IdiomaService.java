package com.proyecto.peliculasNuevo.services;

import com.proyecto.peliculasNuevo.entities.Idioma;
import com.proyecto.peliculasNuevo.repositories.IIdiomaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
}