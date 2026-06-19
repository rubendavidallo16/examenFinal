package com.examen.pokemonapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PokemonResponseDTO {
    private String uuid;
    private String nombre;
    private String descripcion;
    private TipoPokemonResponseDTO tipoPokemon;
    private LocalDate fechaDescubrimiento;
    private Integer generacion;
    private EntrenadorResponseDTO entrenador;
}
