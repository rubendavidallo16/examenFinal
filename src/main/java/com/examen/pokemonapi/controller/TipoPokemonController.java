package com.examen.pokemonapi.controller;

import com.examen.pokemonapi.dto.TipoPokemonResponseDTO;
import com.examen.pokemonapi.service.TipoPokemonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tipos-pokemon")
@RequiredArgsConstructor
@Tag(name = "Tipo de Pokémon", description = "Endpoints para la gestión de tipos de pokémon")
public class TipoPokemonController {

    private final TipoPokemonService tipoPokemonService;

    @PostMapping
    @Operation(summary = "Crear un nuevo tipo de pokémon", description = "Registra un tipo de pokémon en la base de datos.")
    public ResponseEntity<TipoPokemonResponseDTO> crearTipo(@RequestParam String descripcion) {
        TipoPokemonResponseDTO response = tipoPokemonService.crearTipo(descripcion);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los tipos de pokémon", description = "Retorna la lista de todos los tipos de pokémon registrados.")
    public ResponseEntity<List<TipoPokemonResponseDTO>> obtenerTodos() {
        List<TipoPokemonResponseDTO> response = tipoPokemonService.obtenerTodos();
        return ResponseEntity.ok(response);
    }
}
