package com.example.formation.services.fascade;

import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;

import java.util.List;

public interface CreditService {

    CreditResponseDto createCredit(CreditRequestDto creditRequestDto);
    CreditResponseDto archiveCredit(Long creditId);
    CreditResponseDto updateCredit(Long creditId, CreditRequestDto creditRequestDto);
    List<CreditResponseDto> getCreditsByFormateur(Long formateurId);
    void deleteCredit(Long creditId);
    List<CreditResponseDto> findAllCredits();
    List<CreditResponseDto> getArchivedCredits();
    CreditResponseDto findCreditById(Long creditId);
}