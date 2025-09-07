package com.proyecto.peliculas_nuevo_dto.repositories;

import com.proyecto.peliculas_nuevo_dto.entities.Pelicula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPeliculaRepository extends JpaRepository<Pelicula, Long> {
}
