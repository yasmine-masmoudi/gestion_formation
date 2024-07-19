package com.example.formation.services.Impl;

import com.example.formation.dao.EtudiantDao;
import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.services.fascade.EtudiantService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantDao etudiantDao;
    private final ModelMapper modelMapper;

    public EtudiantServiceImpl(EtudiantDao etudiantDao, ModelMapper modelMapper) {
        this.etudiantDao = etudiantDao;
        this.modelMapper = modelMapper;
    }

    @Override
    public EtudiantResponseDto save(EtudiantRequestDto etudiantRequestDto) {
        EtudiantEntity etudiantEntity = modelMapper.map(etudiantRequestDto, EtudiantEntity.class);
        EtudiantEntity saved = etudiantDao.save(etudiantEntity);
        return modelMapper.map(saved, EtudiantResponseDto.class);
    }

    @Override
    public EtudiantResponseDto findByNom(String nom) {
        EtudiantEntity etudiantEntity = etudiantDao.findByNom(nom);
        return modelMapper.map(etudiantEntity, EtudiantResponseDto.class);
    }

    @Override
    public void delete(Long id) {
        etudiantDao.deleteById(id);
    }

    @Override
    public EtudiantEntity archiverEtudiant(Long id) {
        Optional<EtudiantEntity> etudiantOpt = etudiantDao.findById(id);
        if (etudiantOpt.isPresent()) {
            EtudiantEntity etudiant = etudiantOpt.get();
            etudiant.setStatut("archivé");
            return etudiantDao.save(etudiant);
        } else {
            throw new EntityNotFoundException("Etudiant not found with id " + id);
        }
    }

    @Override
    public EtudiantResponseDto findById(Long id) {
        EtudiantEntity etudiantEntity = etudiantDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found"));
        return modelMapper.map(etudiantEntity, EtudiantResponseDto.class);
    }

    @Override
    public EtudiantResponseDto update(EtudiantRequestDto etudiantRequestDto, Long id) {
        Optional<EtudiantEntity> etudiantOptional = etudiantDao.findById(id);
        if (etudiantOptional.isPresent()) {
            EtudiantEntity etudiantEntity = etudiantOptional.get();

            // Utiliser ModelMapper pour mapper les données de etudiantRequestDto vers etudiantEntity
            modelMapper.map(etudiantRequestDto, etudiantEntity);

            // Enregistrer les modifications dans la base de données
            EtudiantEntity updated = etudiantDao.save(etudiantEntity);
            return modelMapper.map(updated, EtudiantResponseDto.class);
        } else {
            throw new EntityNotFoundException("Etudiant not found with id " + id);
        }
    }

    @Override
    public List<EtudiantResponseDto> findAll() {
        return etudiantDao.findAll().stream().map(el -> modelMapper.map(el,EtudiantResponseDto.class))
                .collect(Collectors.toList());
    }
}
