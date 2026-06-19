package com.examen.pokemonapi.repository;

import com.examen.pokemonapi.model.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {
    Optional<Entrenador> findByUuid(String uuid);
    Optional<Entrenador> findByEmail(String email);
    boolean existsByEmail(String email);
}
