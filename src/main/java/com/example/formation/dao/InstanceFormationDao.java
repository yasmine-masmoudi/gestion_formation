package com.example.formation.dao;

import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.InstanceFormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface InstanceFormationDao extends JpaRepository<InstanceFormationEntity,Long> {
    List<InstanceFormationEntity> findByName(String name);


    List<InstanceFormationEntity> findByNameAndDebut(String name, Date debut);


    List<InstanceFormationEntity> findByNameAndFin(String name, Date fin);


    List<InstanceFormationEntity> findByNameAndSession(String name, int session);


    List<InstanceFormationEntity> findByNameAndStatut(String name, String statut);
}
