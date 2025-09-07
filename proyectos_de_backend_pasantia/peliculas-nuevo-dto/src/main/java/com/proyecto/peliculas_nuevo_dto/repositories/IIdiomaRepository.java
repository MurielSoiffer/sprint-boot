package com.proyecto.peliculas_nuevo_dto.repositories;

import com.proyecto.peliculas_nuevo_dto.dto.IdiomaDTO;
import com.proyecto.peliculas_nuevo_dto.entities.Idioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IIdiomaRepository extends JpaRepository<Idioma,Long> {
}
