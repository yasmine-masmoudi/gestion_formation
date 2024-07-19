package com.example.formation.services.fascade;

import com.example.formation.models.InstanceFormationEntity;
import org.hibernate.mapping.List;

import java.util.Date;

public interface InstanceFormation {
     InstanceFormationEntity saveInstanceFormation(InstanceFormationEntity instanceFormationEntity) throws IllegalArgumentException;


     InstanceFormationEntity updateInstanceFormation(Long id, InstanceFormationEntity instanceFormationEntity) throws IllegalArgumentException;


     InstanceFormationEntity findInstanceFormationById(Long id);


     List<InstanceFormationEntity> findAllInstanceFormations();


     void deleteInstanceFormationById(Long id);


     void validateInstanceFormation(InstanceFormationEntity instanceFormationEntity) throws IllegalArgumentException;


     boolean instanceFormationExists(InstanceFormationEntity instanceFormationEntity);


     List<InstanceFormationEntity> InstanceFormationEntity(Date startDate, Date endDate);
}
