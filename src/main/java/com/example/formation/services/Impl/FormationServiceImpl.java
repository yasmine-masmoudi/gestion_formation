package com.example.formation.services.Impl;

import com.example.formation.dao.FormationDao;
import com.example.formation.dao.MatiereDao;
import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;

import com.example.formation.dto.MatiereResponseDto;
import com.example.formation.mappers.FormationMapper;
import com.example.formation.mappers.MatiereMapper;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.MatiereEntity;
import com.example.formation.services.fascade.FormationService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
@Service
public class FormationServiceImpl implements FormationService {
    private final FormationDao formationDao;
    private final FormationMapper formationMapper ;



    public FormationServiceImpl(FormationDao formationDao, FormationMapper formationMapper) {
        this.formationDao = formationDao;
        this.formationMapper = formationMapper;

    }

    @Override
    public FormationResponseDTO saveFormation(FormationRequestDto formation) {
        FormationEntity formationEntity = formationMapper.toEntity(formation);
        List<FormationEntity> existingFormation = formationDao.findByTitre(formationEntity.getTitre());
        if (existingFormation != null && !existingFormation.isEmpty()) {
            throw new IllegalArgumentException("Une formation avec ce nom existe déjà.");
        }
        formationEntity.setDate_creation(LocalDate.now().toString());
        FormationEntity saved = formationDao.save(formationEntity);
        return formationMapper.toResponseDto(saved);
    }

    @Override
    public FormationResponseDTO findById(Long ID) {
        FormationEntity formationEntity = formationDao.findById(ID)
                .orElseThrow(() -> new EntityNotFoundException("Formation not found"));
        return formationMapper.toResponseDto(formationEntity);

    }

   /* @Override
    public List<FormationResponseDTO> findBydate_archivage(Date date) {
        List<FormationEntity> formationEntities = formationDao.findByDate_archivage(date);
        return formationMapper.toResponseDtoList(formationEntities);
    }*/

    @Override
    public List<FormationResponseDTO> getAllFormations() {
        return formationDao.findAll().stream()
                .map(formationMapper::toResponseDto)
                .collect(Collectors.toList());
    }


    @Override
    public List<FormationResponseDTO> findbytitre(String titre) {
        List<FormationEntity> formationEntities = formationDao.findByTitre(titre);
        return formationMapper.toResponseDtoList(formationEntities);
    }

    @Override
    public FormationResponseDTO archiverFormation(Long Id) {
      FormationEntity formationEntity=formationDao.findById(Id).
              orElseThrow(() -> new EntityNotFoundException("formation not found with id " + Id));
      formationEntity.setStatut("archivé");
     // formationEntity.setDate_archivage(Date);
      FormationEntity updated=formationDao.save(formationEntity);
      return formationMapper.toResponseDto(updated);

    }

    @Override
    public FormationResponseDTO updateFormation(FormationRequestDto formation, Long id) {
        FormationEntity existingFormation = formationDao.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Formation avec ID " + id + " n'existe pas."));
        formationMapper.updateFormationFromDto(formation, existingFormation);


        existingFormation.setTitre(formation.getTitre());
        existingFormation.setNiveau(formation.getNiveau());
        existingFormation.setDescription(formation.getDescription());
        existingFormation.setStatut(formation.getStatut());

        existingFormation.setDate_modification(LocalDate.now().toString());

        FormationEntity updatedFormation = formationDao.save(existingFormation);


        return formationMapper.toResponseDto(updatedFormation);
    }

    @Override
    public List<FormationResponseDTO> findbyniveau(String niveau) {
        List<FormationEntity> formationEntities = formationDao.findByniveau(niveau);
        return formationMapper.toResponseDtoList(formationEntities);
    }
}
