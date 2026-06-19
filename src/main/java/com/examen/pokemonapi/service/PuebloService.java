package com.examen.pokemonapi.service;

import com.examen.pokemonapi.dto.PuebloResponseDTO;
import com.examen.pokemonapi.model.Pueblo;
import com.examen.pokemonapi.repository.PuebloRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PuebloService {

    private final PuebloRepository puebloRepository;

    @Transactional
    public PuebloResponseDTO crearPueblo(String nombre) {
        if (puebloRepository.findByNombreIgnoreCase(nombre).isPresent()) {
            throw new IllegalArgumentException("El pueblo ya existe");
        }
        Pueblo pueblo = Pueblo.builder().nombre(nombre).build();
        Pueblo guardado = puebloRepository.save(pueblo);
        return mapToPuebloResponse(guardado);
    }

    @Transactional(readOnly = true)
    public List<PuebloResponseDTO> obtenerTodos() {
        return puebloRepository.findAll().stream()
                .map(this::mapToPuebloResponse)
                .collect(Collectors.toList());
    }

    public PuebloResponseDTO mapToPuebloResponse(Pueblo pueblo) {
        if (pueblo == null) return null;
        return PuebloResponseDTO.builder()
                .uuid(pueblo.getUuid())
                .nombre(pueblo.getNombre())
                .build();
    }
}
