package com.example.formation.services.fascade;

import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;
import com.example.formation.models.EnseignementKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CreditService {

    CreditResponseDto createCredit(CreditRequestDto creditRequestDto);
    CreditResponseDto archiveCredit(Long creditId);
    CreditResponseDto updateCredit(Long creditId, CreditRequestDto creditRequestDto);
    Page<CreditResponseDto> getCreditsByFormateur(Long formateurId, Pageable pageable);
    void deleteCredit(Long creditId);
    Page<CreditResponseDto> findAllCredits(Pageable pageable);
    Page<CreditResponseDto> getArchivedCredits(Pageable pageable);
    CreditResponseDto findCreditById(Long creditId);
    public void verserAvance(Long creditId, double montant);
    public boolean estPaye(EnseignementKey enseignementId);
    Page<CreditResponseDto> filterCredits(String statut, String type, String startDate, String endDate, Double montantComplet,Pageable pageable);

}