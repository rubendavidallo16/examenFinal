package com.examen.pokemonapi.repository;

import com.examen.pokemonapi.model.Pokemon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, UUID> {
    List<Pokemon> findByTipoIgnoreCase(String tipo);
    List<Pokemon> findByEntrenadorId(UUID entrenadorId);
}
