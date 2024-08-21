package com.example.formation.services.Impl;

import com.example.formation.dao.FormationDao;
import com.example.formation.dao.InstanceFormationDao;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.mappers.InstanceFormationMapper;
import com.example.formation.services.fascade.FormationService;
import com.example.formation.services.fascade.InstanceFormationService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class InstanceFormationServiceImpl implements InstanceFormationService {
    InstanceFormationDao instanceFormationDao;
    InstanceFormationMapper instanceFormationMapper;

    @Autowired
   /* private EnseignementService enseignementService;*/


    private FormationService formationService;

    public InstanceFormationServiceImpl(InstanceFormationDao instanceFormationDao, FormationDao formationDao,FormationService formationService) {
        this.instanceFormationDao=instanceFormationDao;

        this.instanceFormationMapper=InstanceFormationMapper.INSTANCE;
        this.formationService=formationService;

    }

    @Override
    public InstanceFormationResponseDto saveInstanceFormation(InstanceFormationRequestDto Instanceformation) {
    InstanceFormationEntity formationEntity=instanceFormationMapper.toEntity(Instanceformation);
    formationEntity.setDate_creation(LocalDate.now().toString());
    InstanceFormationEntity SAVED=instanceFormationDao.save(formationEntity);
    return instanceFormationMapper.toResponseDto(SAVED);

    }

    @Override
    public InstanceFormationResponseDto findById(Long ID) {
      InstanceFormationEntity formationEntity=instanceFormationDao.findById(ID).
              orElseThrow(()-> new EntityNotFoundException("InstanceFormation not found"));;
              return instanceFormationMapper.toResponseDto(formationEntity);
    }

    @Override
    public List<InstanceFormationResponseDto> findBydate_archivage(String date) {
       return  instanceFormationDao.findBydate_archivage(date).stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InstanceFormationResponseDto> getAllInstanceFormations(){
       return  instanceFormationDao.findAll().stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InstanceFormationResponseDto> findbyprix(int i ,int prix) {
        return instanceFormationDao.findByPrixBetween(i,prix).stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InstanceFormationResponseDto> findbydatedebut(String debut) {
        return instanceFormationDao.findByDebut(debut).stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InstanceFormationResponseDto> findbysession(int session) {
        return instanceFormationDao.findBysession(session).stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InstanceFormationResponseDto> findbyfin(String fin) {
        return instanceFormationDao.findByfin( fin).stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<InstanceFormationResponseDto> findbystatut(String statut) {

        return instanceFormationDao.findByStatut(statut).stream()
                .map(instanceFormationMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public InstanceFormationResponseDto updateInstanceFormation(InstanceFormationRequestDto Instanceformation, Long ID) {
        InstanceFormationEntity saved= instanceFormationDao.findById(ID).
                orElseThrow(() -> new EntityNotFoundException("InstanceFormation not found"));
        instanceFormationMapper.updateEntityFromDto(Instanceformation,saved);
        FormationResponseDTO formationResponseDTO = formationService.findById(Instanceformation.getFormationId());

        // Convert the DTO back to entity or use the entity as needed
        FormationEntity formation = new FormationEntity();
        formation.setId(formationResponseDTO.getId());
        // Set other properties if necessary

        saved.setFormation(formation);




        saved.setDate_modification(String.valueOf(Instanceformation.getDateModification()));
        saved.setDate_archivage(String.valueOf(Instanceformation.getDateArchivage()));
        saved.setStatut(Instanceformation.getStatut());
        saved.setDebut(String.valueOf(Instanceformation.getDebut()));
        saved.setFin(String.valueOf(Instanceformation.getFin()));
       /* saved.setEnseignements(Instanceformation.getEnseignements());*/

        InstanceFormationEntity updatedInstanceFormation = instanceFormationDao.save(saved);

        return instanceFormationMapper.toResponseDto(updatedInstanceFormation);
    }


}