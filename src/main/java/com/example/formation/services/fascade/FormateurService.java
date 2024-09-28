package com.example.formation.services.fascade;

import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;

import java.util.List;

public interface FormateurService {
    FormateurResponseDto createFormateur(FormateurRequestDto dto);
    FormateurResponseDto updateFormateur(Long id,FormateurRequestDto dto);
    FormateurResponseDto archiveFormateur(long id);
    FormateurResponseDto getFormateurById(long id);
    List<FormateurResponseDto> getAllFormateurs();
    List<FormateurResponseDto> getArchivedFormateurs();
    void deleteArchivedFormateur(Long id);
    List<FormateurResponseDto> filterFormateurs(String nom, String prenom, String numTel, String email, String specialite, String statut,String cin);
}
