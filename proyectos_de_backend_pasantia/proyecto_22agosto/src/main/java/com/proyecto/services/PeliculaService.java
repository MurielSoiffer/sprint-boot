package com.proyecto.services;

import com.proyecto.entities.Peliculas;
import com.proyecto.repositories.IPeliculaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;

@Service
public class PeliculaService {
    @Autowired
    IPeliculaRepository peliculaRepository;

    public ArrayList<Peliculas> getPeliculas() {return (ArrayList<Peliculas>) peliculaRepository.findAll();}

    public Peliculas savePeliculas(Peliculas pelicula){return peliculaRepository.save(pelicula);}

    public Optional<Peliculas> getById(Long id){         //El tipo optional puede devolver un tipo o devolver null
        return peliculaRepository.findById(id);
    }

    public Peliculas updateById(Peliculas request, Long id){
        Peliculas pelicula = peliculaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("pelicula no encontrada"));

        pelicula.setNombre(request.getNombre());

        return peliculaRepository.save(pelicula);
    }

    public void deletePeliculas(Long id){
        try{
            peliculaRepository.deleteById(id);
        } catch (Exception e){
        }
    }


}
