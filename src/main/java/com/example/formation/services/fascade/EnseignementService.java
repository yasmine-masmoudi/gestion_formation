package com.example.formation.services.fascade;

import com.example.formation.dto.EnseignementFormateurDto;
import com.example.formation.dto.EnseignementInstanceDto;
import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.models.EnseignementKey;

import java.util.List;

public interface EnseignementService {
    EnseignementInstanceDto createEnseignement(EnseignementRequestDto enseignementRequestDto);
    EnseignementInstanceDto updateEnseignement(EnseignementKey enseignementId, EnseignementRequestDto enseignementRequestDto);
    void archiveEnseignement(EnseignementKey enseignementId);
    void deleteEnseignement(EnseignementKey enseignementId);
    List<EnseignementFormateurDto> findAllEnseignement();
    List<EnseignementFormateurDto> getArchivedEnseignements();
    EnseignementFormateurDto findById(EnseignementKey enseignementId);
    List<EnseignementFormateurDto> findByIdFormateur(Long formateurId);
    public double calculerMontantComplet(EnseignementKey enseignementId);
    List<EnseignementFormateurDto> filterEnseignements(String statut, String startDate, String endDate);








}
