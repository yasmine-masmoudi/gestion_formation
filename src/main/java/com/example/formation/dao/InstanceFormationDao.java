package com.example.formation.dao;

//import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.EtudiantEntity;
import com.example.formation.models.InstanceFormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface InstanceFormationDao extends JpaRepository<InstanceFormationEntity,Long> {






    //List<InstanceFormationEntity> findBydate_archivage(String date);

    List<InstanceFormationEntity> findByStatut(String statut);

    List<InstanceFormationEntity> findByDebut(String startDate);
    List<InstanceFormationEntity> findByfin(String fin);
    List<InstanceFormationEntity> findByPrixBetween(int i, double prix);
   // List<InstanceFormationEntity> findBysession(int session);
}
