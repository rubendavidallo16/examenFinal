package com.examen.pokemonapi.repository;

import com.examen.pokemonapi.model.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, UUID> {
    Optional<Entrenador> findByEmail(String email);
    boolean existsByEmail(String email);
}
