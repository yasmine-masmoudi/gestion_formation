package com.example.formation.services.Impl;

import com.example.formation.dao.MatiereDao;
import com.example.formation.dto.MatiereRequestDto;
import com.example.formation.dto.MatiereResponseDto;
import com.example.formation.mappers.MatiereMapper;
import com.example.formation.models.MatiereEntity;
import com.example.formation.services.fascade.MatiereService;
import jakarta.persistence.EntityNotFoundException;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MatiereServiceImpl implements MatiereService {
 private  MatiereDao matiereDao;
 private MatiereMapper matiereMapper;

    public MatiereServiceImpl(MatiereDao matiereDao ) {
        this.matiereDao = matiereDao;
        this.matiereMapper=MatiereMapper.INSTANCE;
    }


    @Override
    public MatiereResponseDto saveMatiere(MatiereRequestDto matiereRequestDTO) {
        MatiereEntity matiere=matiereMapper.toEntity(matiereRequestDTO);
        MatiereEntity Exsist=matiereDao.findBynom(matiere.getNom()).
        orElseThrow(() -> new EntityNotFoundException("Matiere not found"));
         if(Exsist!=null)
         {
             throw new IllegalArgumentException("Une matiere avec ce nom existe déjà.");

         }
        else {
            MatiereEntity SAVED=matiereDao.save(matiere);
            return matiereMapper.toResponseDto(SAVED);
         }
    }

    @Override
    public List<MatiereResponseDto> getAllMatieres() {
        return matiereDao.findAll().stream()
                .map(matiereMapper::toResponseDto).collect(Collectors.toList());
    }

    @Override
    public Optional<MatiereResponseDto> getMatiereById(Long id) {
       MatiereEntity matiere=matiereDao.findById(id).
               orElseThrow(() -> new EntityNotFoundException("Matiere not found"));
        return Optional.ofNullable(matiereMapper.toResponseDto(matiere));
    }

    @Override
    public MatiereResponseDto updateMatiere(Long id, MatiereRequestDto matiereRequestDTO) {
        return matiereDao.findById(id).map(existingMatiere -> {
            // Update the entity fields with values from the DTO
            existingMatiere.setNom(matiereRequestDTO.getNom());

            // Convert the List<Long> to List<EnseignementEntity> using the mapper method
           // existingMatiere.setEnseignements(matiereMapper.toEnseignementEntities(matiereRequestDTO.getEnseignementIds()));

            // Convert the List<Long> to List<FormationEntity> using the mapper method
            //existingMatiere.setFormations(matiereMapper.toFormationEntities(matiereRequestDTO.getFormationIds()));

            // Save the updated entity back to the repository
            MatiereEntity updatedMatiere = matiereDao.save(existingMatiere);

            // Convert the updated entity to a MatiereResponseDTO and return it
            return matiereMapper.toResponseDto(updatedMatiere);
        }).orElseThrow(() -> new RuntimeException("Matiere not found with id " + id));

    }

    @Override
    public void deleteMatiere(Long id) {

    }
}
