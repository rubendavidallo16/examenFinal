package com.examen.pokemonapi.repository;

import com.examen.pokemonapi.model.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
    Optional<Pokemon> findByUuid(String uuid);
    List<Pokemon> findByTipoPokemonDescripcionIgnoreCase(String descripcion);
    List<Pokemon> findByEntrenadorUuid(String entrenadorUuid);
}
