package com.examen.pokemonapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonResponseDTO {
    private UUID id;
    private String nombre;
    private String tipo;
    private Integer nivel;
    private EntrenadorResponseDTO entrenador;
}
