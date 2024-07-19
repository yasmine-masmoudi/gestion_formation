package com.example.formation.services.fascade;

import com.example.formation.dao.MatiereDao;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.MatiereEntity;
import jakarta.transaction.Transactional;

import java.util.Date;
import java.util.List;


public interface FormationService {
    FormationEntity saveFormation( FormationEntity formation);
    List<FormationEntity> getAllFormations();
    List<FormationEntity>findbytitre( String titre);
    FormationEntity updateFormation(FormationEntity formation);
    void deleteFormation(Long id);

    @Transactional
    void deleteFormationById(Long id);

    List<FormationEntity> findbyniveau(String niveau);

    }


