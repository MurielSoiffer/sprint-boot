package com.proyecto.controllers;
import com.proyecto.entities.Peliculas;
import com.proyecto.services.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class PelisController {

    @Autowired
    private PeliculaService peliculaService;

    @GetMapping("/peliculas")
    public String mostrarPeliculas(Model model) {
        List<Peliculas> peliculas = peliculaService.getPeliculas();
        System.out.println("Películas encontradas: " + peliculas.size());
        model.addAttribute("peliculas", peliculas);
        return "peliculas";
    }
}