package com.examen.pokemonapi.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "pokemon")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString(exclude = "entrenador")
@EqualsAndHashCode(exclude = "entrenador")
public class Pokemon {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @NotBlank(message = "El nombre del pokémon es obligatorio")
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El tipo del pokémon es obligatorio")
    @Column(nullable = false)
    private String tipo;

    @Column
    private Integer nivel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "entrenador_id")
    private Entrenador entrenador;
}
