package com.example.formation.services.Impl;

import com.example.formation.dao.EtudiantDao;
import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.mappers.EtudiantMapper;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.services.fascade.EtudiantService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantDao etudiantDao;
    private final EtudiantMapper etudiantMapper;

    public EtudiantServiceImpl(EtudiantDao etudiantDao, EtudiantMapper etudiantMapper) {
        this.etudiantDao = etudiantDao;
        this.etudiantMapper = etudiantMapper;
    }

    @Override
    public EtudiantResponseDto save(EtudiantRequestDto etudiantRequestDto) {
        EtudiantEntity etudiantEntity = etudiantMapper.toEntity(etudiantRequestDto);
        EtudiantEntity saved = etudiantDao.save(etudiantEntity);
        return etudiantMapper.toDto(saved);
    }

    @Override
    public EtudiantResponseDto findByNom(String nom) {
        EtudiantEntity etudiantEntity = etudiantDao.findByNom(nom);
        return etudiantMapper.toDto(etudiantEntity);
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
}
