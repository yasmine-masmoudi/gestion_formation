package com.example.formation.dao;

import com.example.formation.models.FormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FormationDao extends JpaRepository<FormationEntity,Long> {
    List<FormationEntity> findByTitre( String titre);
    List<FormationEntity> findByniveau(String niveau);


    List<FormationEntity> findAll();

    List<FormationEntity> findByDate_archivage(String date);


}
