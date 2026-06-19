package com.examen.pokemonapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonRequestDTO {

    @NotBlank(message = "El nombre del pokémon es obligatorio")
    private String nombre;

    private String descripcion;

    @NotBlank(message = "El UUID del tipo de pokémon es obligatorio")
    private String tipoPokemonUuid;

    private LocalDate fechaDescubrimiento;

    private Integer generacion;

    private String entrenadorUuid;
}
