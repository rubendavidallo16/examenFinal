package com.examen.pokemonapi.service;

import com.examen.pokemonapi.dto.EntrenadorResponseDTO;
import com.examen.pokemonapi.dto.PokemonRequestDTO;
import com.examen.pokemonapi.dto.PokemonResponseDTO;
import com.examen.pokemonapi.exception.ResourceNotFoundException;
import com.examen.pokemonapi.model.Entrenador;
import com.examen.pokemonapi.model.Pokemon;
import com.examen.pokemonapi.repository.EntrenadorRepository;
import com.examen.pokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PokemonService {

    private final PokemonRepository pokemonRepository;
    private final EntrenadorRepository entrenadorRepository;

    /**
     * Crea un nuevo pokémon, con entrenador opcional.
     */
    @Transactional
    public PokemonResponseDTO crearPokemon(PokemonRequestDTO pokemonRequest) {
        Entrenador entrenador = null;

        if (pokemonRequest.getEntrenadorId() != null) {
            entrenador = entrenadorRepository.findById(pokemonRequest.getEntrenadorId())
                    .orElseThrow(() -> new ResourceNotFoundException("El entrenador con ID " + pokemonRequest.getEntrenadorId() + " no existe"));
        }

        Pokemon pokemon = Pokemon.builder()
                .nombre(pokemonRequest.getNombre())
                .tipo(pokemonRequest.getTipo())
                .nivel(pokemonRequest.getNivel())
                .entrenador(entrenador)
                .build();

        Pokemon guardado = pokemonRepository.save(pokemon);
        return mapToPokemonResponse(guardado);
    }

    /**
     * Busca todos los pokémon de un tipo específico (case-insensitive).
     */
    @Transactional(readOnly = true)
    public List<PokemonResponseDTO> obtenerPokemonsPorTipo(String tipo) {
        List<Pokemon> pokemons = pokemonRepository.findByTipoIgnoreCase(tipo);
        return pokemons.stream()
                .map(this::mapToPokemonResponse)
                .collect(Collectors.toList());
    }

    // Método de mapeo DTO
    private PokemonResponseDTO mapToPokemonResponse(Pokemon pokemon) {
        EntrenadorResponseDTO entrenadorDTO = null;
        if (pokemon.getEntrenador() != null) {
            entrenadorDTO = EntrenadorResponseDTO.builder()
                    .id(pokemon.getEntrenador().getId())
                    .nombre(pokemon.getEntrenador().getNombre())
                    .email(pokemon.getEntrenador().getEmail())
                    .build();
        }

        return PokemonResponseDTO.builder()
                .id(pokemon.getId())
                .nombre(pokemon.getNombre())
                .tipo(pokemon.getTipo())
                .nivel(pokemon.getNivel())
                .entrenador(entrenadorDTO)
                .build();
    }
}
