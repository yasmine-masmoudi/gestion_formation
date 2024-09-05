package com.example.formation.services.fascade;

import com.example.formation.dto.SeanceRequestDto;
import com.example.formation.dto.SeanceResponseDto;
import com.example.formation.models.SeanceEntity;

import java.util.List;
import java.util.Optional;

public interface SeanceService {
    SeanceEntity save(SeanceRequestDto seance);
    SeanceResponseDto findSeanceById(Long id);
    List<SeanceResponseDto> findAllSeances();
    SeanceResponseDto updateSeance(Long id, SeanceRequestDto seance);
    List< SeanceResponseDto> findSeancesByStatut(String statut);
    Optional<SeanceEntity> findById(Long id); // Utilisez Optional
}
