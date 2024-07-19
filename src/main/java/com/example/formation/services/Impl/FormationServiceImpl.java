package com.example.formation.services.Impl;

import com.example.formation.dao.FormationDao;
import com.example.formation.models.FormationEntity;
import com.example.formation.services.fascade.FormationService;
import jakarta.transaction.Transactional;

import java.time.*;
import java.util.List;

import java.time.LocalDate;

public class FormationServiceImpl implements FormationService{
    FormationDao formationDao;
    public FormationServiceImpl(FormationDao formationDao) {
        this.formationDao = formationDao;
    }


    @Override
    public FormationEntity saveFormation(FormationEntity formation) {
        if(formation.getTitre()==null||formation.getTitre().isEmpty()||formation.getNiveau()==null)
        {
            throw new IllegalArgumentException("Titre de formation est obligatoire");
        }
        List<FormationEntity> existingFormation = formationDao.findByTitre(formation.getTitre());
        if (existingFormation != null && !existingFormation.isEmpty()) {
            throw new IllegalArgumentException("Une formation avec ce nom existe déjà.");


        }




        if (formation.getDate_creation().toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate()
                .isBefore(LocalDate.now(Clock.systemUTC()))) {
            throw new IllegalArgumentException("Formation date cannot be earlier than the current date");
        }
        





        return formationDao.save(formation);
    }




    public List<FormationEntity> getAllFormations() {
        return formationDao.findAll();
    }

    @Override
    public List<FormationEntity> findbytitre(String titre) {
        if(titre==null||titre.isEmpty())
        {
            throw new IllegalArgumentException("Titre de formation est obligatoire");
        }
        return formationDao.findByTitre(titre);
    }


    @Override
    public FormationEntity updateFormation(FormationEntity formation) {
        return null;
    }

    @Override
    @Transactional
    public void deleteFormationById(Long id) {
        if (!formationDao.existsById(id)) {
            throw new IllegalArgumentException("Formation with id " + id + " does not exist");
        }
        formationDao.deleteById(id);
    }

    @Override
    public List<FormationEntity>findbyniveau(String niveau) {
         return formationDao.findByniveau(niveau);
    }


}
