package com.example.formation.services.fascade;

import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.dto.PresenceParSeanceDto;
import org.springframework.data.domain.Page;

import java.util.List;

public interface PresenceEtudiantService {
    PresenceParEtudiantDto save(PresenceEtudiantRequestDto presenceEtudiantRequestDto);
    PresenceParEtudiantDto update(PresenceEtudiantRequestDto presenceEtudiantRequestDto, Long seanceId, Long etudiantId);
    void delete(Long seanceId, Long etudiantId);
    List<PresenceParEtudiantDto> findAll();
    PresenceParEtudiantDto findById(Long seanceId, Long etudiantId);
    List<PresenceParSeanceDto> findBySeance(Long seanceId);
    List<PresenceParEtudiantDto> findByEtudiant(Long etudiantId);

    List<PresenceParSeanceDto> findBySeanceAndPresence(Long seanceId, boolean presence, int page, int size, String sortField);

    List<PresenceParEtudiantDto> findByEtudiantAndPresence(Long etudiantId, boolean presence, int page, int size, String sortField);

    Page<PresenceParEtudiantDto> findAllWithFilters(Long etudiantId, Long seanceId, Boolean presence, int page, int size, String sortField);
}
