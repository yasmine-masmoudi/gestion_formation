package com.example.formation.services.fascade;

import com.example.formation.dto.EnseignementFormateurDto;
import com.example.formation.dto.EnseignementInstanceDto;
import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.models.EnseignementKey;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EnseignementService {
    EnseignementInstanceDto createEnseignement(EnseignementRequestDto enseignementRequestDto);
    EnseignementInstanceDto updateEnseignement(EnseignementKey enseignementId, EnseignementRequestDto enseignementRequestDto);
    void archiveEnseignement(EnseignementKey enseignementId);
    void deleteEnseignement(EnseignementKey enseignementId);
    Page<EnseignementFormateurDto> findAllEnseignement(Pageable pageable);
    Page<EnseignementFormateurDto> getArchivedEnseignements(Pageable pageable);
    EnseignementFormateurDto findById(EnseignementKey enseignementId);
    Page<EnseignementFormateurDto> findByIdFormateur(Long formateurId,Pageable pageable);
    public double calculerMontantComplet(EnseignementKey enseignementId);
    Page<EnseignementFormateurDto> filterEnseignements(String statut, String startDate, String endDate, Pageable pageable);








}
