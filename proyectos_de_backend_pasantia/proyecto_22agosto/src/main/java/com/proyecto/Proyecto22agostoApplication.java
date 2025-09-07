package com.proyecto;

import com.proyecto.entities.Peliculas;
import com.proyecto.services.PeliculaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;


@SpringBootApplication
public class Proyecto22agostoApplication {

	public static void main(String[] args) {
		SpringApplication.run(Proyecto22agostoApplication.class, args);
	}

}
