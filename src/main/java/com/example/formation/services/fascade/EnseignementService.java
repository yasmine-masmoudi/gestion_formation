package com.example.formation.services.fascade;

import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.dto.EnseignementResponseDto;

import java.util.List;

public interface EnseignementService {
    EnseignementResponseDto createEnseignement(EnseignementRequestDto dto);
    EnseignementResponseDto updateEnseignement(Long id, EnseignementRequestDto dto);
    EnseignementResponseDto archiveEnseignement(Long id);
    EnseignementResponseDto getEnseignementById(Long id);
    List<EnseignementResponseDto> getAllEnseignements();
    List<EnseignementResponseDto> getArchivedEnseignements();
    void deleteEnseignement(Long id);
}
