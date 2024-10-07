package com.example.formation.services.fascade;

import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;
import com.example.formation.models.EnseignementKey;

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
    public void verserAvance(Long creditId, double montant);
    public boolean estPaye(EnseignementKey enseignementId);
    List<CreditResponseDto> filterCredits(String statut, String type, String startDate, String endDate, Double montantComplet);

}