package com.examen.pokemonapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PokemonRequestDTO {

    @NotBlank(message = "El nombre del pokémon es obligatorio")
    private String nombre;

    @NotBlank(message = "El tipo del pokémon es obligatorio")
    private String tipo;

    private Integer nivel;

    private UUID entrenadorId;
}
