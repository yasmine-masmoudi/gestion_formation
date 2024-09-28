package com.example.formation.services.Impl;

import com.example.formation.dao.EnseignementDao;
import com.example.formation.dao.FormateurDao;
import com.example.formation.dao.InstanceFormationDao;
import com.example.formation.dao.MatiereDao;
import com.example.formation.dto.EnseignementFormateurDto;
import com.example.formation.dto.EnseignementInstanceDto;
import com.example.formation.dto.EnseignementRequestDto;
import com.example.formation.mappers.EnseignementFormateurMapper;
import com.example.formation.mappers.EnseignementInstanceMapper;
import com.example.formation.models.*;
import com.example.formation.services.fascade.EnseignementService;
import com.example.formation.specifications.EnseignementSpecification;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EnseignementServiceImpl implements EnseignementService{
    private final FormateurDao formateurDao;
    private final InstanceFormationDao instanceFormationDao;
    private final MatiereDao matiereDao;
    private final EnseignementDao enseignementDao;
    private final EnseignementInstanceMapper enseignementInstanceMapper;
    private final EnseignementFormateurMapper enseignementFormateurMapper;
    @Autowired
    public EnseignementServiceImpl(FormateurDao formateurDao, InstanceFormationDao instanceFormationDao,
                                   MatiereDao matiereDao, EnseignementDao enseignementDao,
                                   EnseignementInstanceMapper enseignementInstanceMapper, EnseignementFormateurMapper enseignementFormateurMapper) {
        this.formateurDao = formateurDao;
        this.instanceFormationDao = instanceFormationDao;
        this.matiereDao = matiereDao;
        this.enseignementDao = enseignementDao;
        this.enseignementInstanceMapper = enseignementInstanceMapper;
        this.enseignementFormateurMapper = enseignementFormateurMapper;
    }

    @Override
    public EnseignementInstanceDto createEnseignement(EnseignementRequestDto enseignementRequestDto) {
        // Vérifier que l'instance de formation existe
        InstanceFormationEntity instanceFormation = instanceFormationDao.findById(enseignementRequestDto.getInstanceFormationId())
                .orElseThrow(() -> new RuntimeException("Instance de formation non trouvée"));

        // Vérifier que le formateur existe
        FormateurEntity formateur = formateurDao.findById(enseignementRequestDto.getFormateurId())
                .orElseThrow(() -> new RuntimeException("Formateur non trouvé"));

        // Vérifier que la matière existe
        MatiereEntity matiere = matiereDao.findById(enseignementRequestDto.getMatiereId())
                .orElseThrow(() -> new RuntimeException("Matière non trouvée"));

        // Créer une nouvelle entité Enseignement
        EnseignementEntity enseignementEntity = new EnseignementEntity();
        enseignementEntity.setInstanceFormation(instanceFormation);
        enseignementEntity.setFormateur(formateur);
        enseignementEntity.setMatiere(matiere);
        enseignementEntity.setNbre_heures(enseignementRequestDto.getNbreHeures());
        enseignementEntity.setPrix_heures(enseignementRequestDto.getPrixHeures());

        // Sauvegarder l'entité dans la base de données
        EnseignementEntity savedEnseignement = enseignementDao.save(enseignementEntity);

        // Convertir l'entité sauvegardée en DTO
        return enseignementInstanceMapper.toDto(savedEnseignement);
    }

    @Override
    public EnseignementInstanceDto updateEnseignement(EnseignementKey enseignementId, EnseignementRequestDto enseignementRequestDto) {
        // Rechercher l'entité EnseignementEntity par ID
        EnseignementEntity enseignementEntity = enseignementDao.findById(enseignementId)
                .orElseThrow(() -> new EntityNotFoundException("Enseignement avec ID " + enseignementId + " n'existe pas"));

        // Mettre à jour l'entité avec les nouvelles valeurs du DTO
        // Créer un DTO temporaire avec les nouvelles valeurs
        EnseignementFormateurDto dto = new EnseignementFormateurDto();
        dto.setInstanceformationId(enseignementRequestDto.getInstanceFormationId());
        dto.setFormateurId(enseignementRequestDto.getFormateurId());
        dto.setMatiereId(enseignementRequestDto.getMatiereId());
        dto.setNbreHeures(enseignementRequestDto.getNbreHeures());
        dto.setPrixHeures(enseignementRequestDto.getPrixHeures());

        // Mettre à jour l'entité avec les valeurs du DTO
        enseignementFormateurMapper.updateEntityFromDto(dto, enseignementEntity);

        // Mettre à jour la date de modification
        enseignementEntity.setDate_modification(LocalDate.now().toString());

        // Sauvegarder l'entité mise à jour dans la base de données
        EnseignementEntity updatedEntity = enseignementDao.save(enseignementEntity);

        // Convertir l'entité mise à jour en DTO pour la réponse
        return enseignementInstanceMapper.toDto(updatedEntity);
    }

    @Override
    public void archiveEnseignement(EnseignementKey enseignementId) {
        // Rechercher l'enseignement par clé composée (EnseignementKey)
        EnseignementEntity enseignementEntity = enseignementDao.findById(enseignementId)
                .orElseThrow(() -> new EntityNotFoundException("Enseignement avec ID " + enseignementId + " n'existe pas"));

        // Modifier le statut de l'enseignement à "archivé"
        enseignementEntity.setStatut("archivé");

        // Sauvegarder les modifications dans la base de données
        enseignementDao.save(enseignementEntity);

    }

    @Override
    public void deleteEnseignement(EnseignementKey enseignementId) {
        if (!enseignementDao.existsById(enseignementId)) {
            throw new EntityNotFoundException("Enseignement not found with id " + enseignementId);
        }
        enseignementDao.deleteById(enseignementId);

    }

    @Override
    public List<EnseignementFormateurDto> findAllEnseignement() {
        // Récupérer tous les enseignements
        List<EnseignementEntity> enseignements = enseignementDao.findAll();

        // Mapper chaque entité EnseignementEntity vers un DTO EnseignementFormateurDto
        return enseignements.stream()
                .map(enseignement -> {
                    EnseignementFormateurDto dto = new EnseignementFormateurDto();

                    // Remplir les champs du DTO à partir de l'entité
                    dto.setFormateurId(enseignement.getFormateur().getId());
                    dto.setInstanceformationId(enseignement.getInstanceFormation().getId());
                    dto.setMatiereId(enseignement.getMatiere().getId());
                    dto.setNbreHeures(enseignement.getNbre_heures());
                    dto.setPrixHeures(enseignement.getPrix_heures());

                    // Ajout des informations supplémentaires
                    dto.setMatiereNom(enseignement.getMatiere().getNom());
                    dto.setNomFormation(enseignement.getInstanceFormation().getFormation().getTitre());
                    dto.setDebutInstance(enseignement.getInstanceFormation().getDebut());
                    dto.setFinInstance(enseignement.getInstanceFormation().getFin());

                    return dto;
                })
                .collect(Collectors.toList()); // Convertir le stream en liste
    }

    @Override
    public List<EnseignementFormateurDto> getArchivedEnseignements() {    // Récupérer la liste des enseignements dont le statut est "archivé"
        List<EnseignementEntity> archivedEnseignements = enseignementDao.findByStatut("archivé");

        // Mapper les entités récupérées en DTOs
        return archivedEnseignements.stream()
                .map(enseignementFormateurMapper::toDto) // Utiliser le mapper pour convertir l'entité en DTO
                .collect(Collectors.toList()); // Collecter les DTOs dans une liste
    }

    @Override
    public EnseignementFormateurDto findById(EnseignementKey enseignementKey) {
        // Rechercher l'enseignement par clé composée (EnseignementKey)
        EnseignementEntity enseignementEntity = enseignementDao.findById(enseignementKey)
                .orElseThrow(() -> new EntityNotFoundException("Enseignement avec ID " + enseignementKey + " n'existe pas"));

        // Convertir l'entité trouvée en DTO
        return enseignementFormateurMapper.toDto(enseignementEntity);}
    @Override
    public List<EnseignementFormateurDto> findByIdFormateur(Long formateurId) {
        // Rechercher les enseignements par formateurId
        List<EnseignementEntity> enseignements = enseignementDao.findByFormateurId(formateurId);

        // Convertir les entités trouvées en DTOs
        return enseignements.stream()
                .map(enseignementFormateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public double calculerMontantComplet(EnseignementKey enseignementId) {
        EnseignementEntity enseignement = enseignementDao.findById(enseignementId)
                .orElseThrow(() -> new RuntimeException("Enseignement non trouvé"));
        return enseignement.getPrix_heures() * enseignement.getNbre_heures();
    }

    @Override
    public List<EnseignementFormateurDto> filterEnseignements(String statut, String startDate, String endDate) {
        Specification<EnseignementEntity> spec = Specification.where(EnseignementSpecification.hasStatut(statut))
                .and(EnseignementSpecification.dateCreationBetween(startDate, endDate));

        List<EnseignementEntity> results = enseignementDao.findAll(spec);

        // Mapper les résultats en DTOs
        return results.stream()
                .map(enseignementFormateurMapper::toDto) // Utiliser le mapper pour convertir en DTO
                .collect(Collectors.toList());
    }

}
