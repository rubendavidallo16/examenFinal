package com.examen.pokemonapi.controller;

import com.examen.pokemonapi.dto.LoginRequestDTO;
import com.examen.pokemonapi.dto.LoginResponseDTO;
import com.examen.pokemonapi.dto.PokemonResponseDTO;
import com.examen.pokemonapi.service.EntrenadorService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/entrenador")
@RequiredArgsConstructor
@Tag(name = "Entrenador", description = "Endpoints para la gestión de entrenadores y asignación de pokémons")
public class EntrenadorController {

    private final EntrenadorService entrenadorService;

    @PostMapping("/registro")
    @Operation(summary = "Registrar un entrenador", description = "Registra un nuevo entrenador en la base de datos con contraseña encriptada (BCrypt).")
    public ResponseEntity<LoginResponseDTO> registrar(
            @RequestParam String nombre,
            @RequestParam String email,
            @RequestParam String password) {
        LoginResponseDTO response = entrenadorService.registrarEntrenador(nombre, email, password);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/login")
    @Operation(summary = "Iniciar sesión", description = "Valida las credenciales del entrenador comparando la contraseña con el hash BCrypt guardado.")
    public ResponseEntity<LoginResponseDTO> login(@RequestBody @Valid LoginRequestDTO loginRequest) {
        LoginResponseDTO response = entrenadorService.login(loginRequest);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{uuid}/pokemons")
    @Operation(summary = "Obtener pokémons de un entrenador", description = "Retorna la lista de todos los pokémons asignados al entrenador indicado por su UUID.")
    public ResponseEntity<List<PokemonResponseDTO>> obtenerPokemons(@PathVariable("uuid") UUID uuid) {
        List<PokemonResponseDTO> response = entrenadorService.obtenerPokemonsDeEntrenador(uuid);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{entrenadorUuid}/pokemons/{pokemonUuid}")
    @Operation(summary = "Asignar pokémon a un entrenador", description = "Asigna un pokémon existente al entrenador indicado.")
    public ResponseEntity<PokemonResponseDTO> asignarPokemon(
            @PathVariable("entrenadorUuid") UUID entrenadorUuid,
            @PathVariable("pokemonUuid") UUID pokemonUuid) {
        PokemonResponseDTO response = entrenadorService.asignarPokemon(entrenadorUuid, pokemonUuid);
        return ResponseEntity.ok(response);
    }
}
