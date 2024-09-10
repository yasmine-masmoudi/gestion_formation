package com.example.formation.services.fascade;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.models.EtudiantEntity;

import java.util.List;

public interface EtudiantService {

    EtudiantResponseDto save(EtudiantRequestDto clientRequestDto);

    void delete(Long id);

    public EtudiantResponseDto archiverEtudiant(Long id);

    EtudiantResponseDto findById(Long id);

    EtudiantResponseDto update(EtudiantRequestDto clientRequestDto,Long id);

<<<<<<< Updated upstream
    List<EtudiantResponseDto> findAll();

=======
    Page<EtudiantResponseDto> findAll(int page, int size, String nom, String prenom, String statut, String sortBy);
>>>>>>> Stashed changes

    List<InscriptionEtudiantDto> getInscriptions(Long id);

    List<PresenceParEtudiantDto> getPresencesEtudiant(Long id);

    EtudiantEntity findEntityById(Long id);

}
