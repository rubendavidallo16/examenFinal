package com.examen.pokemonapi.service;

import com.examen.pokemonapi.dto.TipoPokemonResponseDTO;
import com.examen.pokemonapi.model.TipoPokemon;
import com.examen.pokemonapi.repository.TipoPokemonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TipoPokemonService {

    private final TipoPokemonRepository tipoPokemonRepository;

    @Transactional
    public TipoPokemonResponseDTO crearTipo(String descripcion) {
        if (tipoPokemonRepository.findByDescripcionIgnoreCase(descripcion).isPresent()) {
            throw new IllegalArgumentException("El tipo de pokémon ya existe");
        }
        TipoPokemon tipo = TipoPokemon.builder().descripcion(descripcion).build();
        TipoPokemon guardado = tipoPokemonRepository.save(tipo);
        return mapToTipoResponse(guardado);
    }

    @Transactional(readOnly = true)
    public List<TipoPokemonResponseDTO> obtenerTodos() {
        return tipoPokemonRepository.findAll().stream()
                .map(this::mapToTipoResponse)
                .collect(Collectors.toList());
    }

    public TipoPokemonResponseDTO mapToTipoResponse(TipoPokemon tipo) {
        if (tipo == null) return null;
        return TipoPokemonResponseDTO.builder()
                .uuid(tipo.getUuid())
                .descripcion(tipo.getDescripcion())
                .build();
    }
}
