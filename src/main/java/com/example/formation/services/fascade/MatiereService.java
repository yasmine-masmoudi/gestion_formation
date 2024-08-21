package com.example.formation.services.fascade;

import com.example.formation.dto.MatiereRequestDto;

import com.example.formation.dto.MatiereResponseDto;

import java.util.List;
import java.util.Optional;

public interface MatiereService {
    MatiereResponseDto saveMatiere(MatiereRequestDto matiereRequestDTO);


    List<MatiereResponseDto> getAllMatieres();

    Optional<MatiereResponseDto> getMatiereById(Long id);

    MatiereResponseDto updateMatiere(Long id, MatiereRequestDto matiereRequestDTO);


    void deleteMatiere(Long id);
}
