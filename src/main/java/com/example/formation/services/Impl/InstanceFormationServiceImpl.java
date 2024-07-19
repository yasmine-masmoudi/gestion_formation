/*
package com.example.formation.services.Impl;
import com.example.formation.dao.InstanceFormationDao;
import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.services.fascade.InstanceFormationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class InstanceFormationServiceImpl implements InstanceFormationService {

    private final InstanceFormationDao instanceFormationDao;
    private final InstanceFormationMapper instanceFormationMapper;

    @Autowired
    public InstanceFormationServiceImpl(InstanceFormationDao instanceFormationDao, InstanceFormationMapper instanceFormationMapper) {
        this.instanceFormationDao = instanceFormationDao;
        this.instanceFormationMapper = instanceFormationMapper;
    }

    @Override
    public InstanceFormationResponseDto saveInstanceFormation(InstanceFormationRequestDto instanceFormationRequestDto) {
        InstanceFormationEntity instanceFormationEntity = instanceFormationMapper.toEntity(instanceFormationRequestDto);
        instanceFormationEntity = instanceFormationDao.save(instanceFormationEntity);
        return instanceFormationMapper.toResponseDto(instanceFormationEntity);
    }

    @Override
    public InstanceFormationResponseDto updateInstanceFormation(Long id, InstanceFormationRequestDto instanceFormationRequestDto) {
        Optional<InstanceFormationEntity> optionalEntity = instanceFormationDao.findById(id);
        if (optionalEntity.isPresent()) {
            InstanceFormationEntity instanceFormationEntity = optionalEntity.get();
            instanceFormationMapper.updateEntityFromDto(instanceFormationRequestDto, instanceFormationEntity);
            instanceFormationEntity = instanceFormationDao.save(instanceFormationEntity);
            return instanceFormationMapper.toResponseDto(instanceFormationEntity);
        } else {
            // Handle the case where the entity is not found, throw exception or return null
            return null;
        }
    }

    @Override
    public InstanceFormationResponseDto findById(Long id) {
        Optional<InstanceFormationEntity> optionalEntity = instanceFormationDao.findById(id);
        return optionalEntity.map(instanceFormationMapper::toResponseDto).orElse(null);
    }

    @Override
    public void deleteInstanceFormation(Long id) {
        instanceFormationDao.deleteById(id);
    }

    @Override
    public List<InstanceFormationResponseDto> findByStatut(String statut) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByStatut(statut);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByDebutBetween(Date startDate, Date endDate) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByDebutBetween(startDate, endDate);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByFormationId(Long formationId) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByFormationId(formationId);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByPrixBetween(double minPrice, double maxPrice) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByPrixBetween(minPrice, maxPrice);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByStatutAndDebutBeforeAndFinAfter(String statut, Date currentDate1, Date currentDate2) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByStatutAndDebutBeforeAndFinAfter(statut, currentDate1, currentDate2);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByDateCreationAfter(Date date) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByDateCreationAfter(date);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByDateArchivageAfter(Date date) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByDateArchivageAfter(date);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByNbreHeures(int nbreHeures) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByNbreHeures(nbreHeures);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findBySession(int session) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findBySession(session);
        return instanceFormationMapper.toResponseDtoList(entities);
    }

    @Override
    public List<InstanceFormationResponseDto> findByFormationTitre(String titre) {
        List<InstanceFormationEntity> entities = instanceFormationDao.findByFormationTitre(titre);
        return instanceFormationMapper.toResponseDtoList(entities);
    }
}
*/