package com.examen.pokemonapi.service;

import com.examen.pokemonapi.dto.*;
import com.examen.pokemonapi.exception.InvalidCredentialsException;
import com.examen.pokemonapi.exception.ResourceNotFoundException;
import com.examen.pokemonapi.model.*;
import com.examen.pokemonapi.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;
    private final PuebloRepository puebloRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Registra un nuevo entrenador en la base de datos.
     */
    @Transactional
    public LoginResponseDTO registrarEntrenador(
            String nombre,
            String apellido,
            String email,
            String password,
            LocalDate fechaNacimiento,
            LocalDate fechaVinculacion,
            String puebloUuid) {

        if (entrenadorRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Pueblo pueblo = null;
        if (puebloUuid != null && !puebloUuid.trim().isEmpty()) {
            pueblo = puebloRepository.findByUuid(puebloUuid)
                    .orElseThrow(() -> new ResourceNotFoundException("El pueblo con UUID " + puebloUuid + " no existe"));
        }

        Entrenador entrenador = Entrenador.builder()
                .nombre(nombre)
                .apellido(apellido)
                .email(email)
                .password(passwordEncoder.encode(password))
                .fechaNacimiento(fechaNacimiento)
                .fechaVinculacion(fechaVinculacion)
                .pueblo(pueblo)
                .build();

        Entrenador guardado = entrenadorRepository.save(entrenador);
        return mapToLoginResponse(guardado);
    }

    /**
     * Valida las credenciales de un entrenador.
     */
    @Transactional(readOnly = true)
    public LoginResponseDTO login(LoginRequestDTO loginRequest) {
        Entrenador entrenador = entrenadorRepository.findByEmail(loginRequest.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Credenciales incorrectas"));

        if (!passwordEncoder.matches(loginRequest.getPassword(), entrenador.getPassword())) {
            throw new InvalidCredentialsException("Credenciales incorrectas");
        }

        return mapToLoginResponse(entrenador);
    }

    /**
     * Obtiene todos los pokémon de un entrenador.
     */
    @Transactional(readOnly = true)
    public List<PokemonResponseDTO> obtenerPokemonsDeEntrenador(String entrenadorUuid) {
        if (entrenadorRepository.findByUuid(entrenadorUuid).isEmpty()) {
            throw new ResourceNotFoundException("El entrenador con UUID " + entrenadorUuid + " no existe");
        }

        List<Pokemon> pokemons = pokemonRepository.findByEntrenadorUuid(entrenadorUuid);
        return pokemons.stream()
                .map(this::mapToPokemonResponse)
                .collect(Collectors.toList());
    }

    /**
     * Asigna un pokémon existente a un entrenador.
     */
    @Transactional
    public PokemonResponseDTO asignarPokemon(String entrenadorUuid, String pokemonUuid) {
        Entrenador entrenador = entrenadorRepository.findByUuid(entrenadorUuid)
                .orElseThrow(() -> new ResourceNotFoundException("El entrenador con UUID " + entrenadorUuid + " no existe"));

        Pokemon pokemon = pokemonRepository.findByUuid(pokemonUuid)
                .orElseThrow(() -> new ResourceNotFoundException("El pokémon con UUID " + pokemonUuid + " no existe"));

        pokemon.setEntrenador(entrenador);
        Pokemon pokemonActualizado = pokemonRepository.save(pokemon);

        return mapToPokemonResponse(pokemonActualizado);
    }

    // Métodos de mapeo DTO
    public LoginResponseDTO mapToLoginResponse(Entrenador entrenador) {
        if (entrenador == null) return null;
        return LoginResponseDTO.builder()
                .uuid(entrenador.getUuid())
                .nombre(entrenador.getNombre())
                .email(entrenador.getEmail())
                .build();
    }

    public EntrenadorResponseDTO mapToEntrenadorResponse(Entrenador entrenador) {
        if (entrenador == null) return null;

        PuebloResponseDTO puebloDTO = null;
        if (entrenador.getPueblo() != null) {
            puebloDTO = PuebloResponseDTO.builder()
                    .uuid(entrenador.getPueblo().getUuid())
                    .nombre(entrenador.getPueblo().getNombre())
                    .build();
        }

        return EntrenadorResponseDTO.builder()
                .uuid(entrenador.getUuid())
                .nombre(entrenador.getNombre())
                .apellido(entrenador.getApellido())
                .email(entrenador.getEmail())
                .fechaNacimiento(entrenador.getFechaNacimiento())
                .fechaVinculacion(entrenador.getFechaVinculacion())
                .pueblo(puebloDTO)
                .build();
    }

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
            entrenadorDTO = mapToEntrenadorResponse(pokemon.getEntrenador());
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
