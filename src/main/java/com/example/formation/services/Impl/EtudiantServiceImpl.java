package com.example.formation.services.Impl;

import com.example.formation.dao.EtudiantDao;
import com.example.formation.dao.InscriptionDao;
import com.example.formation.dao.PresenceEtudiantDao;
import com.example.formation.dto.*;
import com.example.formation.mappers.EtudiantMapper;
import com.example.formation.mappers.InscriptionMapper;
import com.example.formation.mappers.PresenceEtudiantMapper;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.services.fascade.EtudiantService;
import com.example.formation.services.fascade.InscriptionService;
import com.example.formation.services.fascade.PresenceEtudiantService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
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
    public EtudiantResponseDto save(EtudiantRequestDto etudiantRequestDto) {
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
    public EtudiantResponseDto update(EtudiantRequestDto etudiantRequestDto, Long id) {
        EtudiantEntity etudiantEntity = etudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + id));
        etudiantMapper.updateEntityFromDto(etudiantRequestDto, etudiantEntity);
        EtudiantEntity updated = etudiantDao.save(etudiantEntity);
        return etudiantMapper.toDto(updated);
    }

    @Override
    public Page<EtudiantResponseDto> findAll(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EtudiantEntity> etudiantsPage = etudiantDao.findAll(pageable);
        return etudiantsPage.map(etudiantMapper::toDto);
    }


    @Override
    public List<InscriptionEtudiantDto> getInscriptions(Long id) {
        return inscriptionService.findByEtudiant(id);
    }


    @Override
    public List<PresenceParEtudiantDto> getPresencesEtudiant(Long id) {
        return presenceEtudiantService.findByEtudiant(id);
    }


    @Override
    public Page<EtudiantResponseDto> findByStatut(String statut, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EtudiantEntity> etudiantsPage = etudiantDao.findByStatut(statut, pageable);
        return etudiantsPage.map(etudiantMapper::toDto);
    }

//    @Override
//    public Page<EtudiantResponseDto> findByDateCreationAfter(String date_creation, int page, int size) {
//        Pageable pageable = PageRequest.of(page, size);
//        Page<EtudiantEntity> etudiantsPage = etudiantDao.findByDateCreationAfter(date_creation, pageable);
//        return etudiantsPage.map(etudiantMapper::toDto);
//    }

    @Override
    public Page<EtudiantResponseDto> searchByNomOrPrenom(String query, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<EtudiantEntity> etudiantsPage = etudiantDao.findByNomContainingOrPrenomContaining(query, query, pageable);
        return etudiantsPage.map(etudiantMapper::toDto);
    }

    @Override
    public List<EtudiantResponseDto> findByNumTel(String numTel) {
        return etudiantDao.findByNumTelContaining(numTel)
                .stream()
                .map(etudiantMapper::toDto)
                .collect(Collectors.toList());
    }

}

