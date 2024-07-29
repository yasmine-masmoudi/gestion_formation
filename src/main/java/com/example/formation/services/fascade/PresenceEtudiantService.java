package com.example.formation.services.fascade;

import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceEtudiantResponseDto;

import java.util.List;

public interface PresenceEtudiantService {
    PresenceEtudiantResponseDto save(PresenceEtudiantRequestDto presenceEtudiantRequestDto);
    PresenceEtudiantResponseDto update(PresenceEtudiantRequestDto presenceEtudiantRequestDto, Long seanceId, Long etudiantId);
    void delete(Long seanceId, Long etudiantId);
    List<PresenceEtudiantResponseDto> findAll();
    PresenceEtudiantResponseDto findById(Long seanceId, Long etudiantId);
}
