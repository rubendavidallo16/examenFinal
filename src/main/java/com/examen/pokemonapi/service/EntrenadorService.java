package com.examen.pokemonapi.service;

import com.examen.pokemonapi.dto.EntrenadorResponseDTO;
import com.examen.pokemonapi.dto.LoginRequestDTO;
import com.examen.pokemonapi.dto.LoginResponseDTO;
import com.examen.pokemonapi.dto.PokemonResponseDTO;
import com.examen.pokemonapi.exception.InvalidCredentialsException;
import com.examen.pokemonapi.exception.ResourceNotFoundException;
import com.examen.pokemonapi.model.Entrenador;
import com.examen.pokemonapi.model.Pokemon;
import com.examen.pokemonapi.repository.EntrenadorRepository;
import com.examen.pokemonapi.repository.PokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EntrenadorService {

    private final EntrenadorRepository entrenadorRepository;
    private final PokemonRepository pokemonRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    /**
     * Registra un nuevo entrenador en la base de datos (utilidad adicional para pruebas).
     */
    @Transactional
    public LoginResponseDTO registrarEntrenador(String nombre, String email, String password) {
        if (entrenadorRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("El email ya está registrado");
        }

        Entrenador entrenador = Entrenador.builder()
                .nombre(nombre)
                .email(email)
                .password(passwordEncoder.encode(password)) // Encriptamos con BCrypt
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
    public List<PokemonResponseDTO> obtenerPokemonsDeEntrenador(UUID entrenadorId) {
        if (!entrenadorRepository.existsById(entrenadorId)) {
            throw new ResourceNotFoundException("El entrenador con ID " + entrenadorId + " no existe");
        }

        List<Pokemon> pokemons = pokemonRepository.findByEntrenadorId(entrenadorId);
        return pokemons.stream()
                .map(this::mapToPokemonResponse)
                .collect(Collectors.toList());
    }

    /**
     * Asigna un pokémon existente a un entrenador.
     */
    @Transactional
    public PokemonResponseDTO asignarPokemon(UUID entrenadorId, UUID pokemonId) {
        Entrenador entrenador = entrenadorRepository.findById(entrenadorId)
                .orElseThrow(() -> new ResourceNotFoundException("El entrenador con ID " + entrenadorId + " no existe"));

        Pokemon pokemon = pokemonRepository.findById(pokemonId)
                .orElseThrow(() -> new ResourceNotFoundException("El pokémon con ID " + pokemonId + " no existe"));

        pokemon.setEntrenador(entrenador);
        Pokemon pokemonActualizado = pokemonRepository.save(pokemon);

        return mapToPokemonResponse(pokemonActualizado);
    }

    // Métodos de mapeo DTO
    private LoginResponseDTO mapToLoginResponse(Entrenador entrenador) {
        return LoginResponseDTO.builder()
                .id(entrenador.getId())
                .nombre(entrenador.getNombre())
                .email(entrenador.getEmail())
                .build();
    }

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
