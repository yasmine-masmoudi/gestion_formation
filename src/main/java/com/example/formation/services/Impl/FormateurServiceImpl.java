package com.example.formation.services.Impl;

import com.example.formation.services.fascade.FormateurService;



import com.example.formation.dao.FormateurDao;
import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;
import com.example.formation.models.FormateurEntity;
import com.example.formation.mappers.FormateurMapper; // Importez le bon package
import com.example.formation.services.fascade.FormateurService;
import com.example.formation.specifications.FormateurSpecification;
import jakarta.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FormateurServiceImpl implements FormateurService {

    @Autowired
    private FormateurDao formateurDao;

    private final FormateurMapper formateurMapper = FormateurMapper.INSTANCE;

    @Override
    public FormateurResponseDto createFormateur(FormateurRequestDto dto) {
        FormateurEntity formateurEntity = formateurMapper.toFormateurEntity(dto);
        FormateurEntity savedEntity = formateurDao.save(formateurEntity);
        return formateurMapper.toFormateurResponseDto(savedEntity);
    }

    @Override
    public FormateurResponseDto updateFormateur(Long id, FormateurRequestDto dto) {
        Optional<FormateurEntity> formateurOptional = formateurDao.findById(id);
        if (formateurOptional.isPresent()) {
            FormateurEntity formateurEntity = formateurOptional.get();
            formateurMapper.updateFormateurEntityFromDto(dto, formateurEntity);
            FormateurEntity updated = formateurDao.save(formateurEntity);
            return formateurMapper.toFormateurResponseDto(updated);
        } else {
            throw new EntityNotFoundException("Formateur not found with id " + id);
        }
    }

    @Override
    public FormateurResponseDto archiveFormateur(long id) {
        Optional<FormateurEntity> formateurOpt = formateurDao.findById(id);
        if (formateurOpt.isPresent()) {
            FormateurEntity formateur = formateurOpt.get();
            formateur.setStatut("archivé");
            FormateurEntity updatedFormateur = formateurDao.save(formateur);
            return formateurMapper.toFormateurResponseDto(updatedFormateur);
        } else {
            throw new EntityNotFoundException("Formateur not found with id " + id);
        }
    }

    @Override
    public FormateurResponseDto getFormateurById(long id) {
        FormateurEntity formateurEntity = formateurDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Formateur not found"));
        return formateurMapper.toFormateurResponseDto(formateurEntity);
    }

    @Override
    public List<FormateurResponseDto> getAllFormateurs() {
        return formateurDao.findAll().stream()
                .map(formateurMapper::toFormateurResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<FormateurResponseDto> getArchivedFormateurs() {
        List<FormateurEntity> archivedFormateurs = formateurDao.findByStatut("archivé");
        return archivedFormateurs.stream()
                .map(formateurMapper::toFormateurResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteArchivedFormateur(Long id) {
        formateurDao.deleteById(id);
    }

    @Override
    public List<FormateurResponseDto> filterFormateurs(String nom, String prenom, String numTel, String email, String specialite, String statut) {
        Specification<FormateurEntity> spec = Specification.where(nom != null ? FormateurSpecification.hasNom(nom) : null)
                .and(prenom != null ? FormateurSpecification.hasPrenom(prenom) : null)
                .and(numTel != null ? FormateurSpecification.hasNumTel(numTel) : null)
                .and(email != null ? FormateurSpecification.hasEmail(email) : null)
                .and(specialite != null ? FormateurSpecification.hasSpecialite(specialite) : null)
                .and(statut != null ? FormateurSpecification.hasStatut(statut) : null);

        List<FormateurEntity> formateurs = formateurDao.findAll(spec);

        // Convertir les entités en DTO
        return formateurs.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    private FormateurResponseDto convertToDto(FormateurEntity formateur) {
        return new FormateurResponseDto(
                formateur.getId(),
                formateur.getNom(),
                formateur.getPrenom(),
                formateur.getNum_tel(),
                formateur.getEmail(),
                formateur.getCIN(),
                formateur.getSpecialité(),
                formateur.getStatut(),
                formateur.getDate_creation(),
                formateur.getDate_modification(),
                formateur.getDate_archivage()
        );
    }
}
