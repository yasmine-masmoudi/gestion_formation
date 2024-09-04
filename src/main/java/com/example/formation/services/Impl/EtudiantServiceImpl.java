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
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EtudiantServiceImpl implements EtudiantService {


    private final EtudiantDao etudiantDao;
    private final InscriptionDao inscriptionDao;
    private final PresenceEtudiantDao presenceEtudiantDao;
    private final EtudiantMapper etudiantMapper;
    private final InscriptionMapper inscriptionMapper;
    private final PresenceEtudiantMapper presenceMapper;
    private final InscriptionService inscriptionService;

    @Autowired
    public EtudiantServiceImpl(EtudiantDao etudiantDao, InscriptionDao inscriptionDao, PresenceEtudiantDao presenceEtudiantDao,
                               EtudiantMapper etudiantMapper, InscriptionMapper inscriptionMapper, PresenceEtudiantMapper presenceMapper, InscriptionService yassmine, InscriptionService inscriptionService) {
        this.etudiantDao = etudiantDao;
        this.inscriptionDao = inscriptionDao;
        this.presenceEtudiantDao = presenceEtudiantDao;
        this.etudiantMapper = etudiantMapper;
        this.inscriptionMapper = inscriptionMapper;
        this.presenceMapper = presenceMapper;

        this.inscriptionService = inscriptionService;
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
    public List<EtudiantResponseDto> findAll() {
        return etudiantDao.findAll().stream()
                .map(etudiantMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public List<InscriptionEtudiantDto> getInscriptions(Long id) {
        return inscriptionDao.findByEtudiantId(id).stream()
                .map(inscriptionMapper::toEtudiantDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<PresenceParEtudiantDto> getPresencesEtudiant(Long id) {
        return presenceEtudiantDao.findByEtudiantId(id).stream()
                .map(presenceMapper::toDto)
                .collect(Collectors.toList());
    }

}

