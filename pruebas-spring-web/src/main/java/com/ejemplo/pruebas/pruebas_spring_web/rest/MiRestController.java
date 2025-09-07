package com.ejemplo.pruebas.pruebas_spring_web.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MiRestController {
    @GetMapping("/")
    public String saludo(){
        return "Hola personas de Argentina";
    }
}
