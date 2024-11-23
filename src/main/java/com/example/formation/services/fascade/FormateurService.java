package com.example.formation.services.fascade;

import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;

public interface FormateurService {
    FormateurResponseDto createFormateur(FormateurRequestDto dto);
    FormateurResponseDto updateFormateur(Long id,FormateurRequestDto dto);
    FormateurResponseDto archiveFormateur(long id);
    FormateurResponseDto getFormateurById(long id);
    Page<FormateurResponseDto> getAllFormateurs(Pageable pageable);
    Page<FormateurResponseDto> getArchivedFormateurs(Pageable pageable);
    void deleteArchivedFormateur(Long id);
    Page<FormateurResponseDto> filterFormateurs(String nom, String prenom, String numTel, String email, String specialite, String statut,String cin,Pageable pageable);
}
