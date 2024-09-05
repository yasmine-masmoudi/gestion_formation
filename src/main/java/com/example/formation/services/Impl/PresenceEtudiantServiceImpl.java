package com.example.formation.services.Impl;

import com.example.formation.dao.PresenceEtudiantDao;
import com.example.formation.dao.EtudiantDao;
import com.example.formation.dao.SeanceDao;
import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.dto.PresenceParSeanceDto;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.mappers.PresenceEtudiantMapper;
import com.example.formation.models.PresenceEtudiantEntity;
import com.example.formation.models.PresenceEtudiantKey;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.SeanceEntity;
import com.example.formation.services.fascade.PresenceEtudiantService;
import com.example.formation.services.fascade.SeanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PresenceEtudiantServiceImpl implements PresenceEtudiantService {

    private final PresenceEtudiantDao presenceEtudiantDao;
    private final EtudiantDao etudiantDao;
    private final SeanceService seanceService; // Remplacez le DAO par le service
    private final PresenceEtudiantMapper mapper;

    @Autowired
    public PresenceEtudiantServiceImpl(PresenceEtudiantDao presenceEtudiantDao, EtudiantDao etudiantDao, SeanceDao seanceDao, SeanceService seanceService, PresenceEtudiantMapper mapper) {
        this.presenceEtudiantDao = presenceEtudiantDao;
        this.etudiantDao = etudiantDao;
        this.seanceService = seanceService;
        this.mapper = mapper;
    }

    @Override
    public PresenceParEtudiantDto save(PresenceEtudiantRequestDto presenceEtudiantRequestDto) {
        EtudiantEntity etudiant = etudiantDao.findById(presenceEtudiantRequestDto.getEtudiantId())
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + presenceEtudiantRequestDto.getEtudiantId()));
        SeanceEntity seance = seanceService.findById(presenceEtudiantRequestDto.getSeanceId())
                .orElseThrow(() -> new EntityNotFoundException("Seance not found with id " + presenceEtudiantRequestDto.getSeanceId()));


        PresenceEtudiantEntity presenceEtudiantEntity = mapper.toEntity(presenceEtudiantRequestDto);

        PresenceEtudiantKey id = new PresenceEtudiantKey(presenceEtudiantRequestDto.getSeanceId(), presenceEtudiantRequestDto.getEtudiantId());
        presenceEtudiantEntity.setId(id);

        presenceEtudiantEntity.setEtudiant(etudiant);
        presenceEtudiantEntity.setSeance(seance);

        PresenceEtudiantEntity saved = presenceEtudiantDao.save(presenceEtudiantEntity);

        return mapper.toDto(saved);
    }

    @Override
    public PresenceParEtudiantDto update(PresenceEtudiantRequestDto presenceEtudiantRequestDto, Long seanceId, Long etudiantId) {
        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Presence not found with id " + id));

        presenceEtudiantEntity.setPresence(presenceEtudiantRequestDto.isPresence());

        PresenceEtudiantEntity updated = presenceEtudiantDao.save(presenceEtudiantEntity);
        return mapper.toDto(updated);
    }

    @Override
    public void delete(Long seanceId, Long etudiantId) {
        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
        presenceEtudiantDao.deleteById(id);
    }

    @Override
    public List<PresenceParEtudiantDto> findAll() {
        return presenceEtudiantDao.findAll().stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PresenceParEtudiantDto findById(Long seanceId, Long etudiantId) {
        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Presence not found with id " + id));

        return mapper.toDto(presenceEtudiantEntity);
    }

    @Override
    public List<PresenceParSeanceDto> findBySeance(Long seanceId) {
        return presenceEtudiantDao.findAll().stream()
                .filter(presence -> presence.getSeance().getId().equals(seanceId))
                .map(mapper::toDtoForSeance)
                .collect(Collectors.toList());
    }

    @Override
    public List<PresenceParEtudiantDto> findByEtudiant(Long etudiantId) {
        return presenceEtudiantDao.findAll().stream()
                .filter(presence -> presence.getEtudiant().getId().equals(etudiantId))
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
