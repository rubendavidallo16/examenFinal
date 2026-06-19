package com.examen.pokemonapi.repository;

import com.examen.pokemonapi.model.Pueblo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PuebloRepository extends JpaRepository<Pueblo, Long> {
    Optional<Pueblo> findByUuid(String uuid);
    Optional<Pueblo> findByNombreIgnoreCase(String nombre);
}
