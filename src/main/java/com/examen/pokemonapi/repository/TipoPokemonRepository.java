package com.examen.pokemonapi.repository;

import com.examen.pokemonapi.model.TipoPokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TipoPokemonRepository extends JpaRepository<TipoPokemon, Long> {
    Optional<TipoPokemon> findByUuid(String uuid);
    Optional<TipoPokemon> findByDescripcionIgnoreCase(String descripcion);
}
