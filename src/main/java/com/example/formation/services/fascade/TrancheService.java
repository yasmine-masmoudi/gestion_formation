package com.example.formation.services.fascade;

import com.example.formation.dto.TrancheRequestDto;
import com.example.formation.dto.TrancheResponseDto;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface TrancheService {
    TrancheResponseDto save(TrancheRequestDto trancheRequestDto);
    TrancheResponseDto update(TrancheRequestDto trancheRequestDto, Long trancheId);
    void delete(Long trancheId);
    TrancheResponseDto findById(Long trancheId);
    List<TrancheResponseDto> findAll(Pageable pageable, String statut, Double valeur, String type);
    TrancheResponseDto archiver(Long trancheId);
    List<TrancheResponseDto> findArchived();
}
