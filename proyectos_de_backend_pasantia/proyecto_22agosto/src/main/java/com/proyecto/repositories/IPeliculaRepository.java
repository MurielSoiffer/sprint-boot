package com.proyecto.repositories;

import com.proyecto.entities.Peliculas;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IPeliculaRepository extends JpaRepository<Peliculas, Long> {
}