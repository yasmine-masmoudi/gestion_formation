package com.example.formation.services.Impl;

import com.example.formation.dao.EtudiantDao;
import com.example.formation.dao.FormateurDao;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.FormateurEntity;
import com.example.formation.models.FormationEntity;
import com.example.formation.services.fascade.FormateurService;
import jakarta.persistence.EntityNotFoundException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FormateurServiceImpl implements FormateurService {
    @Autowired
    private FormateurDao formateurDao;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public FormateurResponseDto createFormateur(FormateurRequestDto dto) {
        // Convertir FormateurRequestDto en FormateurEntity
        FormateurEntity formateurEntity = modelMapper.map(dto, FormateurEntity.class);

        // Sauvegarder l'entité dans la base de données
        FormateurEntity savedEntity = formateurDao.save(formateurEntity);

        // Convertir l'entité sauvegardée en FormateurResponseDto
        return modelMapper.map(savedEntity, FormateurResponseDto.class);
    }

    @Override
    public FormateurResponseDto updateFormateur(Long id, FormateurRequestDto dto) {
        Optional<FormateurEntity> formateurOptional   = formateurDao.findById(id);
        if (formateurOptional.isPresent()) {
            FormateurEntity formateurEntity = formateurOptional.get();

            // Utiliser ModelMapper pour mapper les données de formateurRequestDto vers formateurEntity
            modelMapper.map(dto, formateurEntity);

            // Enregistrer les modifications dans la base de données
            FormateurEntity updated = formateurDao.save(formateurEntity);
            return modelMapper.map(updated, FormateurResponseDto.class);
        } else {
            throw new EntityNotFoundException("Formateur not found with id " + id);
        }
    }

    @Override
    public FormateurEntity archiveFormateur(long id) {
        Optional<FormateurEntity> formateurOpt = formateurDao.findById(id);
        if (formateurOpt.isPresent()) {
            FormateurEntity formateur = formateurOpt.get();
            formateur.setStatut("archivé");
            return formateurDao.save(formateur);
        } else {
            throw new EntityNotFoundException("Etudiant not found with id " + id);
        }
    }

    @Override
    public FormateurResponseDto getFormateurById(long id) {
        FormateurEntity formateurEntity = formateurDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Formateur not found"));
        return modelMapper.map(formateurEntity, FormateurResponseDto.class);
    }

    @Override
    public List<FormateurResponseDto> getAllFormateurs() {
        return formateurDao.findAll().stream().map(el -> modelMapper.map(el,FormateurResponseDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public List<FormateurResponseDto> getArchivedFormateurs() {
        return List.of();
    }

    @Override
    public void deleteArchivedFormateur(Long id) {
        formateurDao.deleteById(id);

    }
}
