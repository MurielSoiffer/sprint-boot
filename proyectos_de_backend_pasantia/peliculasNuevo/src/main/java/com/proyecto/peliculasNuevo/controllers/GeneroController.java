package com.proyecto.peliculasNuevo.controllers;

import com.proyecto.peliculasNuevo.entities.Genero;
import com.proyecto.peliculasNuevo.services.GeneroService;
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