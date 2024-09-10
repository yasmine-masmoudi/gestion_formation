package com.example.formation.dao;

import com.example.formation.models.EtudiantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EtudiantDao extends JpaRepository<EtudiantEntity,Long>, JpaSpecificationExecutor<EtudiantEntity> {

}
