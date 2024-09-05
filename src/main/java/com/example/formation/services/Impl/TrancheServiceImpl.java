package com.example.formation.services.Impl;

import com.example.formation.dao.TrancheDao;
import com.example.formation.dao.InscriptionDao;
import com.example.formation.dto.TrancheRequestDto;
import com.example.formation.dto.TrancheResponseDto;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.mappers.TrancheMapper;
import com.example.formation.models.TrancheEntity;
import com.example.formation.models.InscriptionEntity;
import com.example.formation.services.fascade.InscriptionService;
import com.example.formation.services.fascade.TrancheService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrancheServiceImpl implements TrancheService {

    private final TrancheDao trancheDao;
    private final InscriptionService inscriptionService;
    private final TrancheMapper trancheMapper;

    @Autowired
    public TrancheServiceImpl(TrancheDao trancheDao, InscriptionDao inscriptionDao, InscriptionService inscriptionService, TrancheMapper trancheMapper) {
        this.trancheDao = trancheDao;
        this.inscriptionService = inscriptionService;
        this.trancheMapper = trancheMapper;
    }

    @Override
    public TrancheResponseDto save(TrancheRequestDto trancheRequestDto) {
        InscriptionEntity inscription = inscriptionService.findById(trancheRequestDto.getInscriptionId())
                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + trancheRequestDto.getInscriptionId()));

        TrancheEntity trancheEntity = trancheMapper.toEntity(trancheRequestDto);
        trancheEntity.setInscription(inscription);

        TrancheEntity saved = trancheDao.save(trancheEntity);

        return trancheMapper.toDto(saved);
    }

    @Override
    public TrancheResponseDto update(TrancheRequestDto trancheRequestDto, Long trancheId) {
        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
                .orElseThrow(() -> new EntityNotFoundException("Tranche non trouvée avec l'id " + trancheId));

        trancheMapper.toEntity(trancheRequestDto); // Utilise MapStruct pour mapper les champs
        trancheEntity.setValeur(trancheRequestDto.getValeur());
        trancheEntity.setType(trancheRequestDto.getType());
        trancheEntity.setDate(trancheRequestDto.getDate());
        trancheEntity.setStatut(trancheRequestDto.getStatut());
        trancheEntity.setDate_creation(trancheRequestDto.getDateCreation());
        trancheEntity.setDate_modification(trancheRequestDto.getDateModification());
        trancheEntity.setDate_archivage(trancheRequestDto.getDateArchivage());

        TrancheEntity updated = trancheDao.save(trancheEntity);

        return trancheMapper.toDto(updated);
    }

    @Override
    public void delete(Long trancheId) {
        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
                .orElseThrow(() -> new EntityNotFoundException("Tranche non trouvée avec l'id " + trancheId));
        trancheDao.delete(trancheEntity);
    }

    @Override
    public TrancheResponseDto findById(Long trancheId) {
        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
                .orElseThrow(() -> new EntityNotFoundException("Tranche non trouvée avec l'id " + trancheId));
        return trancheMapper.toDto(trancheEntity);
    }

    @Override
    public List<TrancheResponseDto> findAll() {
        return trancheDao.findAll().stream()
                .map(trancheMapper::toDto)
                .collect(Collectors.toList());
    }


    @Override
    public TrancheResponseDto archiver(Long trancheId) {
        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
                .orElseThrow(() -> new EntityNotFoundException("Tranche non trouvée avec l'id " + trancheId));
        trancheEntity.setStatut("archived");
        TrancheEntity archivedEntity = trancheDao.save(trancheEntity);
        return trancheMapper.toDto(archivedEntity);
    }

    @Override
    public List<TrancheResponseDto> findArchived() {
        return trancheDao.findByStatut("archived").stream()
                .map(trancheMapper::toDto)
                .collect(Collectors.toList());
    }


}
