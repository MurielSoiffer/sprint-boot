package com.proyecto.peliculasNuevo.controllers;

import com.proyecto.peliculasNuevo.entities.Idioma;
import com.proyecto.peliculasNuevo.services.IdiomaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/idiomas")
public class IdiomaController {

    @Autowired
    private IdiomaService idiomaService;

    @PostMapping
    public ResponseEntity<Idioma> save(@RequestBody Idioma idioma) {
        Idioma savedIdioma = this.idiomaService.save(idioma);
        return new ResponseEntity<>(savedIdioma, HttpStatus.CREATED);
    }

    @GetMapping
    public List<Idioma> get() {
        return this.idiomaService.getAll();
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Optional<Idioma>> getById(@PathVariable("id") Long id) {
        Optional<Idioma> idioma = this.idiomaService.getById(id);
        if (idioma.isPresent()) {
            return new ResponseEntity<>(idioma, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}