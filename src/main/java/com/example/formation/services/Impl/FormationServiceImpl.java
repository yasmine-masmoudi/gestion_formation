package com.example.formation.services.Impl;

import com.example.formation.dao.FormationDao;
import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;

import com.example.formation.mappers.FormationMapper;
import com.example.formation.models.FormationEntity;
import com.example.formation.services.fascade.FormationService;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;

public class FormationServiceImpl implements FormationService {
    private final FormationDao formationDao;
    private final FormationMapper formationMapper;

    public FormationServiceImpl(FormationDao formationDao) {
        this.formationDao = formationDao;
        this.formationMapper = FormationMapper.INSTANCE;
    }

    @Override
    public FormationResponseDTO saveFormation(FormationRequestDto formation) {
        FormationEntity formationEntity = formationMapper.toEntity(formation);

        List<FormationEntity> existingFormation = formationDao.findByTitre(formationEntity.getTitre());
        if (existingFormation != null && !existingFormation.isEmpty()) {
            throw new IllegalArgumentException("Une formation avec ce nom existe déjà.");
        }

        FormationEntity saved = formationDao.save(formationEntity);
        return formationMapper.toResponseDto(saved);
    }

    @Override
    public FormationResponseDTO findById(Long ID) {
        FormationEntity formationEntity = formationDao.findById(ID)
                .orElseThrow(() -> new EntityNotFoundException("Formation not found"));
        return formationMapper.toResponseDto(formationEntity);
    }

    @Override
    public List<FormationResponseDTO> findBydate_archivage(String date) {
        List<FormationEntity> formationEntities = formationDao.findByDate_archivage(date);
        return formationMapper.toResponseDtoList(formationEntities);
    }



    @Override
    public List<FormationResponseDTO> getAllFormations() {
        return List.of();
    }

    @Override
    public List<FormationResponseDTO> findbytitre(String titre) {
        List<FormationEntity> formationEntities = formationDao.findByTitre(titre);
        return formationMapper.toResponseDtoList(formationEntities);
    }







    @Override
    public FormationResponseDTO updateFormation(FormationRequestDto formation, Long ID) {
        // Implement update logic
        return null;
    }

    @Override
    public void deleteFormation(long id) {
        // Implement delete logic
    }

    @Override
    public List<FormationResponseDTO> findbyniveau(String niveau) {
        List<FormationEntity> formationEntities = formationDao.findByniveau(niveau);
        return formationMapper.toResponseDtoList(formationEntities);
    }
}
