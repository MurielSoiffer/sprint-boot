package com.proyecto.peliculas_nuevo_dto.repositories;

import com.proyecto.peliculas_nuevo_dto.entities.Genero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IGeneroRepository extends JpaRepository<Genero, Long> {
}
