package com.proyecto.peliculasNuevo;

import com.proyecto.peliculasNuevo.controllers.PeliculaController;
import com.proyecto.peliculasNuevo.services.PeliculaService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.autoconfigure.orm.jpa.HibernateJpaAutoConfiguration;

@SpringBootApplication
public class PeliculasNuevoApplication {

	public static void main(String[] args) {
		SpringApplication.run(PeliculasNuevoApplication.class, args);
	}

}
