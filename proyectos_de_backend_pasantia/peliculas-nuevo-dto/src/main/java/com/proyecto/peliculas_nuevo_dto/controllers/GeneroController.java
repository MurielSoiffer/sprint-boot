package com.proyecto.peliculas_nuevo_dto.controllers;

import com.proyecto.peliculas_nuevo_dto.dto.GeneroDTO;
import com.proyecto.peliculas_nuevo_dto.entities.Genero;
import com.proyecto.peliculas_nuevo_dto.services.GeneroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/generos")
public class GeneroController {

    @Autowired
    private GeneroService generoService;

    @PostMapping
    public ResponseEntity<Genero> save(@RequestBody Genero genero) {
        Genero saved = this.generoService.save(genero);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Genero> get() {
        return this.generoService.getAll();
    }

    @GetMapping("/api")
    public List<GeneroDTO> getDTO() {
        return this.generoService.findBy();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Optional<Genero>> getById(@PathVariable("id") Long id) {
        Optional<Genero> genero = this.generoService.getById(id);
        if (genero.isPresent()) {
            return new ResponseEntity<>(genero, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
