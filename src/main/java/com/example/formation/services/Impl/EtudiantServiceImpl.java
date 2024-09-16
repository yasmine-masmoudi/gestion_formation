package com.example.formation.services.Impl;

import com.example.formation.dao.EtudiantDao;
import com.example.formation.dto.*;
import com.example.formation.mappers.EtudiantMapper;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.services.fascade.EtudiantService;
import com.example.formation.services.fascade.InscriptionService;
import com.example.formation.services.fascade.PresenceEtudiantService;
import com.example.formation.specifications.EtudiantSpecification;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EtudiantServiceImpl implements EtudiantService {


    private final EtudiantDao etudiantDao;
    private final EtudiantMapper etudiantMapper;
    private final InscriptionService inscriptionService;
    private final PresenceEtudiantService presenceEtudiantService;

    @Autowired
    public EtudiantServiceImpl(EtudiantDao etudiantDao, EtudiantMapper etudiantMapper,
                               InscriptionService inscriptionService, PresenceEtudiantService presenceEtudiantService) {
        this.etudiantDao = etudiantDao;
        this.etudiantMapper = etudiantMapper;
        this.inscriptionService = inscriptionService;
        this.presenceEtudiantService = presenceEtudiantService;
    }

    @Override
    public EtudiantResponseDto save(@Valid EtudiantRequestDto etudiantRequestDto) {
        EtudiantEntity etudiantEntity = etudiantMapper.toEntity(etudiantRequestDto);
        EtudiantEntity saved = etudiantDao.save(etudiantEntity);
        return etudiantMapper.toDto(saved);
    }

    @Override
    public void delete(Long id) {
        if (!etudiantDao.existsById(id)) {
            throw new EntityNotFoundException("Etudiant not found with id " + id);
        }
        etudiantDao.deleteById(id);
    }

    @Override
    public EtudiantResponseDto archiverEtudiant(Long id) {
        EtudiantEntity etudiantEntity = etudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + id));
        etudiantEntity.setStatut("archivé");
        EtudiantEntity updated = etudiantDao.save(etudiantEntity);
        return etudiantMapper.toDto(updated);
    }

    @Override
    public EtudiantResponseDto findById(Long id) {
        EtudiantEntity etudiantEntity = etudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + id));
        return etudiantMapper.toDto(etudiantEntity);
    }

    @Override
    public EtudiantResponseDto update(@Valid EtudiantRequestDto etudiantRequestDto, Long id) {
        EtudiantEntity etudiantEntity = etudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + id));
        etudiantMapper.updateEntityFromDto(etudiantRequestDto, etudiantEntity);
        EtudiantEntity updated = etudiantDao.save(etudiantEntity);
        return etudiantMapper.toDto(updated);
    }

    @Override
    public Page<EtudiantResponseDto> findAll(int page, int size, String nom, String prenom, String statut, String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy));

        Specification<EtudiantEntity> spec = Specification.where(null);

        if (nom != null && !nom.isEmpty()) {
            spec = spec.and(EtudiantSpecification.hasNom(nom));
        }
        if (prenom != null && !prenom.isEmpty()) {
            spec = spec.and(EtudiantSpecification.hasPrenom(prenom));
        }
        if (statut != null && !statut.isEmpty()) {
            spec = spec.and(EtudiantSpecification.hasStatut(statut));
        }

        Page<EtudiantEntity> etudiantsPage = etudiantDao.findAll(spec, pageable);
        return etudiantsPage.map(etudiantMapper::toDto);

    }

    @Override
    public List
            <InscriptionEtudiantDto> getInscriptions(Long id) {
        return inscriptionService.findByEtudiant(id);
    }

    @Override
    public List<PresenceParEtudiantDto> getPresencesEtudiant(Long id) {
        return presenceEtudiantService.findByEtudiant(id);
    }

    @Override
    public EtudiantEntity findEntityById(Long id) {
        return etudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant non trouvé avec l'id " + id));
    }

    @Override
    public Page<EtudiantResponseDto> findByStatut(String statut, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<EtudiantEntity> spec = EtudiantSpecification.hasStatut(statut);

        Page<EtudiantEntity> etudiantsPage = etudiantDao.findAll(spec, pageable);
        return etudiantsPage.map(etudiantMapper::toDto);
    }

    @Override
    public Page<EtudiantResponseDto> searchByNomOrPrenom(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<EtudiantEntity> spec = Specification.where(EtudiantSpecification.hasNom(query))
                .or(EtudiantSpecification.hasPrenom(query));

        Page<EtudiantEntity> etudiantsPage = etudiantDao.findAll(spec, pageable);
        return etudiantsPage.map(etudiantMapper::toDto);
    }

    @Override
    public List<EtudiantResponseDto> findByNumTel(String numTel) {
        List<EtudiantEntity> etudiants = etudiantDao.findByNumTel(numTel); // Correct type from DAO: EtudiantEntity
        return etudiants.stream()
                .map(etudiantMapper::toDto) // Mapping Entity to DTO
                .collect(Collectors.toList()); // Collecting the result as List<EtudiantResponseDto>
    }



}

