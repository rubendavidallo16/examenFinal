package com.examen.pokemonapi.service;

import com.examen.pokemonapi.dto.*;
import com.examen.pokemonapi.exception.ResourceNotFoundException;
import com.examen.pokemonapi.model.*;
import com.examen.pokemonapi.repository.*;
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
    private final TipoPokemonRepository tipoPokemonRepository;

    /**
     * Crea un nuevo pokémon, con entrenador opcional.
     */
    @Transactional
    public PokemonResponseDTO crearPokemon(PokemonRequestDTO pokemonRequest) {
        TipoPokemon tipo = tipoPokemonRepository.findByUuid(pokemonRequest.getTipoPokemonUuid())
                .orElseThrow(() -> new ResourceNotFoundException("El tipo de pokémon con UUID " + pokemonRequest.getTipoPokemonUuid() + " no existe"));

        Entrenador entrenador = null;
        if (pokemonRequest.getEntrenadorUuid() != null && !pokemonRequest.getEntrenadorUuid().trim().isEmpty()) {
            entrenador = entrenadorRepository.findByUuid(pokemonRequest.getEntrenadorUuid())
                    .orElseThrow(() -> new ResourceNotFoundException("El entrenador con UUID " + pokemonRequest.getEntrenadorUuid() + " no existe"));
        }

        Pokemon pokemon = Pokemon.builder()
                .nombre(pokemonRequest.getNombre())
                .descripcion(pokemonRequest.getDescripcion())
                .tipoPokemon(tipo)
                .fechaDescubrimiento(pokemonRequest.getFechaDescubrimiento())
                .generacion(pokemonRequest.getGeneracion())
                .entrenador(entrenador)
                .build();

        Pokemon guardado = pokemonRepository.save(pokemon);
        return mapToPokemonResponse(guardado);
    }

    /**
     * Busca todos los pokémon de un tipo específico (case-insensitive).
     */
    @Transactional(readOnly = true)
    public List<PokemonResponseDTO> obtenerPokemonsPorTipo(String tipoDescripcion) {
        List<Pokemon> pokemons = pokemonRepository.findByTipoPokemonDescripcionIgnoreCase(tipoDescripcion);
        return pokemons.stream()
                .map(this::mapToPokemonResponse)
                .collect(Collectors.toList());
    }

    // Método de mapeo DTO
    public PokemonResponseDTO mapToPokemonResponse(Pokemon pokemon) {
        if (pokemon == null) return null;

        TipoPokemonResponseDTO tipoDTO = null;
        if (pokemon.getTipoPokemon() != null) {
            tipoDTO = TipoPokemonResponseDTO.builder()
                    .uuid(pokemon.getTipoPokemon().getUuid())
                    .descripcion(pokemon.getTipoPokemon().getDescripcion())
                    .build();
        }

        EntrenadorResponseDTO entrenadorDTO = null;
        if (pokemon.getEntrenador() != null) {
            Entrenador entrenador = pokemon.getEntrenador();
            PuebloResponseDTO puebloDTO = null;
            if (entrenador.getPueblo() != null) {
                puebloDTO = PuebloResponseDTO.builder()
                        .uuid(entrenador.getPueblo().getUuid())
                        .nombre(entrenador.getPueblo().getNombre())
                        .build();
            }
            entrenadorDTO = EntrenadorResponseDTO.builder()
                    .uuid(entrenador.getUuid())
                    .nombre(entrenador.getNombre())
                    .apellido(entrenador.getApellido())
                    .email(entrenador.getEmail())
                    .fechaNacimiento(entrenador.getFechaNacimiento())
                    .fechaVinculacion(entrenador.getFechaVinculacion())
                    .pueblo(puebloDTO)
                    .build();
        }

        return PokemonResponseDTO.builder()
                .uuid(pokemon.getUuid())
                .nombre(pokemon.getNombre())
                .descripcion(pokemon.getDescripcion())
                .tipoPokemon(tipoDTO)
                .fechaDescubrimiento(pokemon.getFechaDescubrimiento())
                .generacion(pokemon.getGeneracion())
                .entrenador(entrenadorDTO)
                .build();
    }
}
