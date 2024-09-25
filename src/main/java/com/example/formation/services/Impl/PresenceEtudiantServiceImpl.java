package com.example.formation.services.Impl;

import com.example.formation.dao.PresenceEtudiantDao;
import com.example.formation.dao.EtudiantDao;
import com.example.formation.dto.PresenceEtudiantRequestDto;
import com.example.formation.dto.PresenceParEtudiantDto;
import com.example.formation.dto.PresenceParSeanceDto;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.SeanceEntity;
import com.example.formation.models.PresenceEtudiantEntity;
import com.example.formation.models.PresenceEtudiantKey;
import com.example.formation.mappers.PresenceEtudiantMapper;
import com.example.formation.mappers.PresenceParEtudiantMapper;
import com.example.formation.mappers.PresenceParSeanceMapper;
import com.example.formation.services.fascade.SeanceService;
import com.example.formation.services.fascade.PresenceEtudiantService;
import com.example.formation.specifications.PresenceEtudiantSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

import static com.example.formation.specifications.PresenceEtudiantSpecification.hasEtudiantId;
import static com.example.formation.specifications.PresenceEtudiantSpecification.hasSeanceId;

@Service
public class PresenceEtudiantServiceImpl implements PresenceEtudiantService {

    private final PresenceEtudiantDao presenceEtudiantDao;
    private final EtudiantDao etudiantDao;
    private final SeanceService seanceService;
    private final PresenceEtudiantMapper presenceEtudiantMapper;
    private final PresenceParEtudiantMapper presenceParEtudiantMapper;
    private final PresenceParSeanceMapper presenceParSeanceMapper;

    @Autowired
    public PresenceEtudiantServiceImpl(
            PresenceEtudiantDao presenceEtudiantDao,
            EtudiantDao etudiantDao,
            SeanceService seanceService,
            PresenceEtudiantMapper presenceEtudiantMapper,
            PresenceParEtudiantMapper presenceParEtudiantMapper,
            PresenceParSeanceMapper presenceParSeanceMapper) {
        this.presenceEtudiantDao = presenceEtudiantDao;
        this.etudiantDao = etudiantDao;
        this.seanceService = seanceService;
        this.presenceEtudiantMapper = presenceEtudiantMapper;
        this.presenceParEtudiantMapper = presenceParEtudiantMapper;
        this.presenceParSeanceMapper = presenceParSeanceMapper;
    }

    @Override
    public PresenceParEtudiantDto save(PresenceEtudiantRequestDto presenceEtudiantRequestDto) {
        EtudiantEntity etudiant = etudiantDao.findById(presenceEtudiantRequestDto.getEtudiantId())
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + presenceEtudiantRequestDto.getEtudiantId()));
        SeanceEntity seance = seanceService.findById(presenceEtudiantRequestDto.getSeanceId())
                .orElseThrow(() -> new EntityNotFoundException("Seance not found with id " + presenceEtudiantRequestDto.getSeanceId()));

        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantMapper.toEntity(presenceEtudiantRequestDto);

        PresenceEtudiantKey id = new PresenceEtudiantKey(presenceEtudiantRequestDto.getSeanceId(), presenceEtudiantRequestDto.getEtudiantId());
        presenceEtudiantEntity.setId(id);

        presenceEtudiantEntity.setEtudiant(etudiant);
        presenceEtudiantEntity.setSeance(seance);

        PresenceEtudiantEntity saved = presenceEtudiantDao.save(presenceEtudiantEntity);

        return presenceParEtudiantMapper.toDto(saved);
    }

    @Override
    public PresenceParEtudiantDto update(PresenceEtudiantRequestDto presenceEtudiantRequestDto, Long seanceId, Long etudiantId) {
        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Presence not found with id " + id));

        presenceEtudiantEntity.setPresence(presenceEtudiantRequestDto.isPresence());

        PresenceEtudiantEntity updated = presenceEtudiantDao.save(presenceEtudiantEntity);
        return presenceParEtudiantMapper.toDto(updated);
    }

    @Override
    public void delete(Long seanceId, Long etudiantId) {
        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
        presenceEtudiantDao.deleteById(id);
    }

    @Override
    public List<PresenceParEtudiantDto> findAll() {
        return presenceEtudiantDao.findAll().stream()
                .map(presenceParEtudiantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PresenceParEtudiantDto findById(Long seanceId, Long etudiantId) {
        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Presence not found with id " + id));

        return presenceParEtudiantMapper.toDto(presenceEtudiantEntity);
    }

    @Override
    public List<PresenceParSeanceDto> findBySeance(Long seanceId) {
        Specification<PresenceEtudiantEntity> seanceSpec = hasSeanceId(seanceId);
        return presenceEtudiantDao.findAll(seanceSpec).stream()
                .map(presenceParSeanceMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PresenceParEtudiantDto> findByEtudiant(Long etudiantId) {
        Specification<PresenceEtudiantEntity> etudiantSpec = hasEtudiantId(etudiantId);
        return presenceEtudiantDao.findAll(etudiantSpec).stream()
                .map(presenceParEtudiantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PresenceParSeanceDto> findBySeanceAndPresence(Long seanceId, boolean presence, int page, int size, String sortField) {
        Specification<PresenceEtudiantEntity> seanceSpec = PresenceEtudiantSpecification.hasSeanceId(seanceId)
                .and(PresenceEtudiantSpecification.hasPresence(presence));

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField));

        Page<PresenceEtudiantEntity> resultPage = presenceEtudiantDao.findAll(seanceSpec, pageable);

        return resultPage.stream()
                .map(presenceParSeanceMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PresenceParEtudiantDto> findByEtudiantAndPresence(Long etudiantId, boolean presence, int page, int size, String sortField) {
        Specification<PresenceEtudiantEntity> etudiantSpec = PresenceEtudiantSpecification.hasEtudiantId(etudiantId)
                .and(PresenceEtudiantSpecification.hasPresence(presence));

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField));

        Page<PresenceEtudiantEntity> resultPage = presenceEtudiantDao.findAll(etudiantSpec, pageable);

        return resultPage.stream()
                .map(presenceParEtudiantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<PresenceParEtudiantDto> findAllWithFilters(Long etudiantId, Long seanceId, Boolean presence, int page, int size, String sortField) {
        // Créez une spécification vide
        Specification<PresenceEtudiantEntity> spec = Specification.where(null);

        // Appliquer les filtres dynamiques
        if (etudiantId != null) {
            spec = spec.and(PresenceEtudiantSpecification.hasEtudiantId(etudiantId));
        }
        if (seanceId != null) {
            spec = spec.and(PresenceEtudiantSpecification.hasSeanceId(seanceId));
        }
        if (presence != null) {
            spec = spec.and(PresenceEtudiantSpecification.hasPresence(presence));
        }

        // Créez un objet Pageable pour la pagination et le tri
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortField));

        // Recherchez les résultats avec la spécification et la pagination
        Page<PresenceEtudiantEntity> resultPage = presenceEtudiantDao.findAll(spec, pageable);

        // Convertissez les entités en DTOs et retournez la page
        return resultPage.map(presenceParEtudiantMapper::toDto);
    }
}
