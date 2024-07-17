package com.example.formation.dao;

import com.example.formation.models.FormationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface FormationDao extends JpaRepository<FormationEntity,Long> {
    List<FormationEntity> findByTitre( String titre);
    List<FormationEntity> findByniveau(String niveau);





}
