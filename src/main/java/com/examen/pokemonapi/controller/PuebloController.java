package com.examen.pokemonapi.controller;

import com.examen.pokemonapi.dto.PuebloResponseDTO;
import com.examen.pokemonapi.service.PuebloService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pueblos")
@RequiredArgsConstructor
@Tag(name = "Pueblo", description = "Endpoints para la gestión de pueblos")
public class PuebloController {

    private final PuebloService puebloService;

    @PostMapping
    @Operation(summary = "Crear un nuevo pueblo", description = "Registra un pueblo en la base de datos.")
    public ResponseEntity<PuebloResponseDTO> crearPueblo(@RequestParam String nombre) {
        PuebloResponseDTO response = puebloService.crearPueblo(nombre);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los pueblos", description = "Retorna la lista de todos los pueblos registrados.")
    public ResponseEntity<List<PuebloResponseDTO>> obtenerTodos() {
        List<PuebloResponseDTO> response = puebloService.obtenerTodos();
        return ResponseEntity.ok(response);
    }
}
