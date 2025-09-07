package com.proyecto.peliculas_nuevo_dto.controllers;

import com.proyecto.peliculas_nuevo_dto.dto.PeliculaDTO;
import com.proyecto.peliculas_nuevo_dto.entities.Pelicula;
import com.proyecto.peliculas_nuevo_dto.services.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/pelicula")
public class PeliculaController {
    @Autowired
    private PeliculaService peliculaService;

    @PostMapping
    public Pelicula save(@RequestBody Pelicula pelicula){
        return this.peliculaService.save(pelicula);
    }

    @GetMapping
    public List<Pelicula> get(){
        return this.peliculaService.getAll();
    }

    @GetMapping("/api")
    public List<PeliculaDTO> getDto(){
        return this.peliculaService.findBy();
    }

    @GetMapping(path = "/{id}")
    public Optional<Pelicula> getById(@PathVariable("id") Long id){
        return this.peliculaService.getById(id);
    }

    @PutMapping(path = "/{id}")
    public ResponseEntity<Pelicula> updateById(@RequestBody Pelicula request, @PathVariable("id") long id){
        return ResponseEntity.ok(this.peliculaService.updateById(request, id));
    }

    @DeleteMapping(path = "/{id}")
    public void deletePeliculaById(@PathVariable("id") Long id){
        this.peliculaService.deleteById(id);
    }
}

