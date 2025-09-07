package com.proyecto.peliculasNuevo.repositories;

import com.proyecto.peliculasNuevo.entities.Genero;
import com.proyecto.peliculasNuevo.entities.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IGeneroRepository extends JpaRepository<Genero, Long> {
}
