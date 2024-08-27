package com.example.formation.services.Impl;

import com.example.formation.dao.EnseignementDao;
import com.example.formation.dao.FormateurDao;
import com.example.formation.dao.InstanceFormationDao;
import com.example.formation.dao.MatiereDao;
import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.dto.EnseignementResponseDto;
import com.example.formation.mappers.EnseignementMapper;
import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.FormateurEntity;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.MatiereEntity;
import com.example.formation.services.fascade.EnseignementService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EnseignementServiceImpl implements EnseignementService {

    @Autowired
    private EnseignementDao enseignementDao;

    @Autowired
    private FormateurDao formateurDao;

    @Autowired
    private InstanceFormationDao instanceFormationDao;

    @Autowired
    private MatiereDao matiereDao;

    private final EnseignementMapper enseignementMapper = EnseignementMapper.INSTANCE;

    @Override
    public EnseignementResponseDto createEnseignement(EnseignementRequestDto dto) {
        // Fetch entities
        FormateurEntity formateur = formateurDao.findById(dto.getFormateurId())
                .orElseThrow(() -> new EntityNotFoundException("Formateur not found with id " + dto.getFormateurId()));

        InstanceFormationEntity instanceFormation = instanceFormationDao.findById(dto.getInstanceFormationId())
                .orElseThrow(() -> new EntityNotFoundException("InstanceFormation not found with id " + dto.getInstanceFormationId()));

        MatiereEntity matiere = matiereDao.findById(dto.getMatiereId())
                .orElseThrow(() -> new EntityNotFoundException("Matiere not found with id " + dto.getMatiereId()));

        // Create and save EnseignementEntity
        EnseignementEntity enseignementEntity = enseignementMapper.toEnseignementEntity(dto);
        enseignementEntity.setInstanceFormation(instanceFormation);
        enseignementEntity.setFormateur(formateur);
        enseignementEntity.setMatiere(matiere);

        EnseignementEntity savedEntity = enseignementDao.save(enseignementEntity);
        return enseignementMapper.toEnseignementResponseDto(savedEntity);
    }

    @Override
    public EnseignementResponseDto updateEnseignement(Long id, EnseignementRequestDto dto) {
        EnseignementEntity enseignementEntity = enseignementDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enseignement not found with id " + id));

        // Fetch entities for updates
        FormateurEntity formateur = formateurDao.findById(dto.getFormateurId())
                .orElseThrow(() -> new EntityNotFoundException("Formateur not found with id " + dto.getFormateurId()));

        InstanceFormationEntity instanceFormation = instanceFormationDao.findById(dto.getInstanceFormationId())
                .orElseThrow(() -> new EntityNotFoundException("InstanceFormation not found with id " + dto.getInstanceFormationId()));

        MatiereEntity matiere = matiereDao.findById(dto.getMatiereId())
                .orElseThrow(() -> new EntityNotFoundException("Matiere not found with id " + dto.getMatiereId()));

        // Update and save EnseignementEntity
        enseignementMapper.updateEnseignementEntityFromDto(dto, enseignementEntity);
        enseignementEntity.setInstanceFormation(instanceFormation);
        enseignementEntity.setFormateur(formateur);
        enseignementEntity.setMatiere(matiere);

        EnseignementEntity updatedEntity = enseignementDao.save(enseignementEntity);
        return enseignementMapper.toEnseignementResponseDto(updatedEntity);
    }

    @Override
    public EnseignementResponseDto archiveEnseignement(Long id) {
        Optional<EnseignementEntity> enseignementOpt = enseignementDao.findById(id);
        if (enseignementOpt.isPresent()) {
            EnseignementEntity enseignement = enseignementOpt.get();
            enseignement.setStatut("archivé");
            EnseignementEntity updatedEnseignement = enseignementDao.save(enseignement);
            return enseignementMapper.toEnseignementResponseDto(updatedEnseignement);
        } else {
            throw new EntityNotFoundException("Enseignement not found with id " + id);
        }

    }

    @Override
    public EnseignementResponseDto getEnseignementById(Long id) {
        EnseignementEntity enseignementEntity = enseignementDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Enseignement not found with id " + id));
        return enseignementMapper.toEnseignementResponseDto(enseignementEntity);
    }

    @Override
    public List<EnseignementResponseDto> getAllEnseignements() {
        return enseignementDao.findAll().stream()
                .map(enseignementMapper::toEnseignementResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EnseignementResponseDto> getArchivedEnseignements() {
        List<EnseignementEntity> archivedFormateurs = enseignementDao.findByStatut("archivé");
        return archivedFormateurs.stream()
                .map(enseignementMapper::toEnseignementResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteEnseignement(Long id) {
        enseignementDao.deleteById(id);
    }
}
