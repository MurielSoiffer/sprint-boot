package com.proyecto.peliculasNuevo.repositories;

import com.proyecto.peliculasNuevo.entities.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPeliculaRepository extends JpaRepository<Pelicula, Long> {
}
