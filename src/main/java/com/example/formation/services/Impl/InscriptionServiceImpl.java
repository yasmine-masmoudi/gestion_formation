package com.example.formation.services.Impl;

import com.example.formation.dao.InscriptionDao;
import com.example.formation.dao.EtudiantDao;
import com.example.formation.dao.InstanceFormationDao;
import com.example.formation.dto.InscriptionRequestDto;
import com.example.formation.dto.InscriptionResponseDto;
import com.example.formation.exceptions.EntityNotFoundException;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.InscriptionEntity;
import com.example.formation.models.InscriptionKey;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.services.fascade.InscriptionService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InscriptionServiceImpl implements InscriptionService {

    private final InscriptionDao inscriptionDao;
    private final EtudiantDao etudiantDao;
    private final InstanceFormationDao formationDao;
    private final ModelMapper modelMapper;

    @Autowired
    public InscriptionServiceImpl(InscriptionDao inscriptionDao, EtudiantDao etudiantDao, InstanceFormationDao formationDao, ModelMapper modelMapper) {
        this.inscriptionDao = inscriptionDao;
        this.etudiantDao = etudiantDao;
        this.formationDao = formationDao;
        this.modelMapper = modelMapper;
    }

    @Override
    public InscriptionResponseDto save(InscriptionRequestDto inscriptionRequestDto) {
        EtudiantEntity etudiant = etudiantDao.findById(inscriptionRequestDto.getEtudiantId())
                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + inscriptionRequestDto.getEtudiantId()));
        InstanceFormationEntity formation = formationDao.findById(inscriptionRequestDto.getInstFormationId())
                .orElseThrow(() -> new EntityNotFoundException("Formation not found with id " + inscriptionRequestDto.getInstFormationId()));

        InscriptionEntity inscriptionEntity = modelMapper.map(inscriptionRequestDto, InscriptionEntity.class);

        InscriptionKey id = new InscriptionKey(inscriptionRequestDto.getInstFormationId(), inscriptionRequestDto.getEtudiantId());
        inscriptionEntity.setId(id);

        inscriptionEntity.setEtudiant(etudiant);
        inscriptionEntity.setInstanceFormation(formation);

        // Les dates viennent du DTO
        inscriptionEntity.setDate_creation(inscriptionRequestDto.getDateCreation());
        inscriptionEntity.setDate_modification(inscriptionRequestDto.getDateModification());

        InscriptionEntity saved = inscriptionDao.save(inscriptionEntity);

        InscriptionResponseDto responseDto = modelMapper.map(saved, InscriptionResponseDto.class);
        responseDto.setNomFormation(saved.getInstanceFormation().getFormation().getTitre());
        responseDto.setNomEtudiant(saved.getEtudiant().getNom());

        return responseDto;
    }

    @Override
    public InscriptionResponseDto update(InscriptionRequestDto inscriptionRequestDto, Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription not found with id " + id));

        // Mise à jour des champs uniquement si les valeurs sont présentes dans le DTO
        inscriptionEntity.setMontant_complet(inscriptionRequestDto.isMontantComplet());
        if (inscriptionRequestDto.getSomTranches() != 0) {
            inscriptionEntity.setSom_tranches(inscriptionRequestDto.getSomTranches());
        }
        if (inscriptionRequestDto.getDateModification() != null) {
            inscriptionEntity.setDate_modification(inscriptionRequestDto.getDateModification());
        }

        InscriptionEntity updated = inscriptionDao.save(inscriptionEntity);
        return modelMapper.map(updated, InscriptionResponseDto.class);
    }

    @Override
    public void archiverInscription(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription not found with id " + id));

        inscriptionEntity.setStatut("archivé");
        inscriptionEntity.setDate_archivage(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()));
        inscriptionDao.save(inscriptionEntity);
    }

    @Override
    public List<InscriptionResponseDto> findAll() {
        return inscriptionDao.findAll().stream()
                .map(inscription -> {
                    InscriptionResponseDto dto = modelMapper.map(inscription, InscriptionResponseDto.class);
                    dto.setNomFormation(inscription.getInstanceFormation().getFormation().getTitre());
                    dto.setNomEtudiant(inscription.getEtudiant().getNom());
                    dto.setPrenomEtudiant(inscription.getEtudiant().getPrenom());
                    return dto;
                })
                .collect(Collectors.toList());
    }


    @Override
    public InscriptionResponseDto findById(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription not found with id " + id));

        InscriptionResponseDto dto = modelMapper.map(inscriptionEntity, InscriptionResponseDto.class);
        dto.setNomFormation(inscriptionEntity.getInstanceFormation().getFormation().getTitre());
        dto.setNomEtudiant(inscriptionEntity.getEtudiant().getNom());
        return dto;
    }

    @Override
    public void deleteInscription(Long instFormationId, Long etudiantId) {
        InscriptionKey id = new InscriptionKey(instFormationId, etudiantId);
        InscriptionEntity inscriptionEntity = inscriptionDao.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Inscription not found with id " + id));
        inscriptionDao.delete(inscriptionEntity);
    }
}
