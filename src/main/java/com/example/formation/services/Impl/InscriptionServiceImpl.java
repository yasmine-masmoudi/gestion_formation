package com.example.formation.services.Impl;

import com.example.formation.dao.InscriptionDao;
import com.example.formation.dao.EtudiantDao;
import com.example.formation.dao.InstanceFormationDao;
import com.example.formation.dto.*;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.mappers.InscriptionMapper;
import com.example.formation.mappers.InscriptionInstanceMapper;
import com.example.formation.mappers.InscriptionEtudiantMapper;
import com.example.formation.models.*;
import com.example.formation.services.fascade.InscriptionService;
import com.example.formation.specifications.InscriptionSpecifications;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class InscriptionServiceImpl implements InscriptionService {

    private final InscriptionDao inscriptionDao;
    private final EtudiantDao etudiantDao;
    private final InstanceFormationDao formationDao;
    private final InscriptionMapper inscriptionMapper;
    private final InscriptionInstanceMapper inscriptionInstanceMapper;
    private final InscriptionEtudiantMapper inscriptionEtudiantMapper;

    @Autowired
    public InscriptionServiceImpl(
            InscriptionDao inscriptionDao,
            EtudiantDao etudiantDao,
            InstanceFormationDao formationDao,
            InscriptionMapper inscriptionMapper,
            InscriptionInstanceMapper inscriptionInstanceMapper,
            InscriptionEtudiantMapper inscriptionEtudiantMapper) {
        this.inscriptionDao = inscriptionDao;
        this.etudiantDao = etudiantDao;
        this.formationDao = formationDao;
        this.inscriptionMapper = inscriptionMapper;
        this.inscriptionInstanceMapper = inscriptionInstanceMapper;
        this.inscriptionEtudiantMapper = inscriptionEtudiantMapper;
    }

    @Override
    public InscriptionInstanceDto save(InscriptionRequestDto inscriptionRequestDto) {
        EtudiantEntity etudiant = etudiantDao.findById(inscriptionRequestDto.getEtudiantId())
                .orElseThrow(() -> new EntityNotFoundException("Etudiant non trouvé avec l'id " + inscriptionRequestDto.getEtudiantId()));
        InstanceFormationEntity formation = formationDao.findById(inscriptionRequestDto.getInstFormationId())
                .orElseThrow(() -> new EntityNotFoundException("Formation non trouvée avec l'id " + inscriptionRequestDto.getInstFormationId()));

        InscriptionEntity inscriptionEntity = inscriptionMapper.toEntity(inscriptionRequestDto);
        inscriptionEntity.setEtudiant(etudiant);
        inscriptionEntity.setInstanceFormation(formation);

        InscriptionEntity saved = inscriptionDao.save(inscriptionEntity);
        return inscriptionInstanceMapper.toDto(saved);
    }

    @Override
    public InscriptionInstanceDto update(InscriptionRequestDto inscriptionRequestDto, Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + id));

        inscriptionMapper.updateEntityFromDto(inscriptionRequestDto, inscriptionEntity);
        InscriptionEntity updated = inscriptionDao.save(inscriptionEntity);
        return inscriptionInstanceMapper.toDto(updated);
    }

//    @Override
//    public void archiverInscription(Long instFormationId, Long etudiantId) {
//        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
//        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + id));
//
//        inscriptionEntity.setStatut("archivé");
//        inscriptionDao.save(inscriptionEntity);
//    }

    @Override
    public Page<InscriptionEtudiantDto> findAll(Pageable pageable) {
        Page<InscriptionEntity> inscriptionsPage = inscriptionDao.findAll(pageable);
        return inscriptionsPage.map(inscriptionEntity -> {
            InscriptionEtudiantDto dto = inscriptionEtudiantMapper.toDto(inscriptionEntity);
            dto.setMontantComplet(inscriptionEntity.isMontantComplet());
            dto.setSomTranches(inscriptionEntity.getSom_tranches());
            return dto;
        });
    }

    @Override
    public InscriptionEtudiantDto findById(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + id));

        return inscriptionEtudiantMapper.toDto(inscriptionEntity);
    }

    @Override
    public void deleteInscription(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + id));
        inscriptionDao.delete(inscriptionEntity);
    }

    @Override
    public void checkMontantComplet(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + id));

        double sommeTranches = inscriptionEntity.getTranches().stream()
                .mapToDouble(TrancheEntity::getValeur)
                .sum();

        if (sommeTranches >= inscriptionEntity.getInstanceFormation().getPrix()) {
            inscriptionEntity.setMontantComplet(true);
            inscriptionDao.save(inscriptionEntity);
        }
    }

    @Override
    public List<TrancheResponseDto> getTranches(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription non trouvée avec l'id " + id));

        return inscriptionEntity.getTranches().stream()
                .map(tranche -> {
                    TrancheResponseDto dto = new TrancheResponseDto();
                    dto.setId(tranche.getId());
                    dto.setValeur(tranche.getValeur());
                    dto.setType(tranche.getType());
                    dto.setDate(tranche.getDate());
                    dto.setStatut(tranche.getStatut());
                    return dto;
                })
                .collect(Collectors.toList());
    }

//    @Override
//    public List<InscriptionEtudiantDto> afficherListeInscriArchivees() {
//        return inscriptionDao.findByStatut("archivé").stream()
//                .map(inscriptionEtudiantMapper::toDto)
//                .collect(Collectors.toList());
//    }

    @Override
    public List<InscriptionEtudiantDto> findByEtudiant(Long etudiantId) {
        return inscriptionDao.findByEtudiantId(etudiantId).stream()
                .map(inscriptionEtudiantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<InscriptionEntity> findById(InscriptionKey inscriptionId) {
        return inscriptionDao.findById(inscriptionId);
    }

    @Override
    public List<InscriptionEtudiantDto> findByDateRange(String startDate, String endDate) {
        LocalDate start = LocalDate.parse(startDate, DateTimeFormatter.ISO_LOCAL_DATE);
        LocalDate end = LocalDate.parse(endDate, DateTimeFormatter.ISO_LOCAL_DATE);

        return inscriptionDao.findAll().stream()
                .filter(inscription -> {
                    LocalDate dateInscription = LocalDate.parse(inscription.getDate_creation(), DateTimeFormatter.ISO_LOCAL_DATE);
                    return (dateInscription.isAfter(start) || dateInscription.isEqual(start)) && (dateInscription.isBefore(end) || dateInscription.isEqual(end));
                })
                .map(inscriptionEtudiantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InscriptionEtudiantDto> findByStatut(String statut) {
        return inscriptionDao.findByStatut(statut).stream()
                .map(inscriptionEtudiantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<InscriptionEtudiantDto> findByFilters(String statut, String startDate, String endDate, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Specification<InscriptionEntity> spec = Specification.where(null);

        if (statut != null) {
            spec = spec.and(InscriptionSpecifications.hasStatut(statut));
        }

        if (startDate != null && endDate != null) {
            spec = spec.and(InscriptionSpecifications.dateCreationBetween(startDate, endDate));
        }

        Page<InscriptionEntity> inscriptionsPage = inscriptionDao.findAll(spec, pageable);
        return inscriptionsPage.map(inscriptionEtudiantMapper::toDto);
    }
}
