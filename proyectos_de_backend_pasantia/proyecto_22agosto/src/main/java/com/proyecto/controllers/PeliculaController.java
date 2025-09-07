package com.proyecto.controllers;

import com.proyecto.entities.Peliculas;
import com.proyecto.services.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;

@RestController
@RequestMapping("/json/peliculas")
public class PeliculaController {
    @Autowired
    private PeliculaService peliculas;

    @GetMapping
    public ArrayList<Peliculas> getPeliculas() {return this.peliculas.getPeliculas();}

    @PostMapping
    public Peliculas savePeliculas(@RequestBody Peliculas pelicula){return this.peliculas.savePeliculas(pelicula);}

    @GetMapping(path = "/{id}")
    public Optional<Peliculas> getPeliculaById(@PathVariable("id") Long id){
        return this.peliculas.getById(id);
    }

    @PutMapping(path = "/{id}")
    public Peliculas updatePeliculaById(@RequestBody Peliculas request, @PathVariable("id") Long id){
        return this.peliculas.updateById(request, id);
    }

    @DeleteMapping(path = "/{id}")
    public void deleteById(@PathVariable("id") Long id){
        this.peliculas.deletePeliculas(id);
    }
}
