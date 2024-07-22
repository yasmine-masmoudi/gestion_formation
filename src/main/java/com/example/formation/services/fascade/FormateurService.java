package com.example.formation.services.fascade;

import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;
import com.example.formation.models.FormateurEntity;

import java.util.List;

public interface FormateurService {
    FormateurResponseDto createFormateur(FormateurRequestDto dto);
    FormateurResponseDto updateFormateur(Long id,FormateurRequestDto dto);
    FormateurEntity archiveFormateur(long id);
    FormateurResponseDto getFormateurById(long id);
    List<FormateurResponseDto> getAllFormateurs();
    List<FormateurResponseDto> getArchivedFormateurs();
    void deleteArchivedFormateur(Long id);
}
