package com.examen.pokemonapi.controller;

import com.examen.pokemonapi.dto.PokemonRequestDTO;
import com.examen.pokemonapi.dto.PokemonResponseDTO;
import com.examen.pokemonapi.service.PokemonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pokemons")
@RequiredArgsConstructor
@Tag(name = "Pokemon", description = "Endpoints para la creación y consulta de pokémons")
public class PokemonController {

    private final PokemonService pokemonService;

    @PostMapping
    @Operation(summary = "Crear un nuevo pokémon", description = "Crea un pokémon en la base de datos. Se asocia a un tipo de pokémon por su UUID, y se puede asociar opcionalmente a un entrenador indicando su UUID.")
    public ResponseEntity<PokemonResponseDTO> crearPokemon(@RequestBody @Valid PokemonRequestDTO pokemonRequest) {
        PokemonResponseDTO response = pokemonService.crearPokemon(pokemonRequest);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping("/{tipo}")
    @Operation(summary = "Obtener pokémons por tipo", description = "Obtiene una lista de pokémons filtrados por la descripción de su tipo de forma case-insensitive.")
    public ResponseEntity<List<PokemonResponseDTO>> obtenerPokemonsPorTipo(@PathVariable("tipo") String tipo) {
        List<PokemonResponseDTO> response = pokemonService.obtenerPokemonsPorTipo(tipo);
        return ResponseEntity.ok(response);
    }
}
