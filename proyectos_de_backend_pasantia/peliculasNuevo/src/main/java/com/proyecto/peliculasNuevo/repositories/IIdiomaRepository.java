package com.proyecto.peliculasNuevo.repositories;

import com.proyecto.peliculasNuevo.entities.Idioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IIdiomaRepository extends JpaRepository<Idioma,Long> {
}
