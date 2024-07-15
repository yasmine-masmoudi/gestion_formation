package com.example.formation.services.Impl;

import com.example.formation.dao.FormationDao;
import com.example.formation.models.FormationEntity;
import com.example.formation.services.fascade.FormationService;

import java.util.List;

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
    public void deleteFormation(Long id) {

        {
            formationDao.deleteById(id.longValue());
        }

    }

    @Override
    public List<FormationEntity>findbyniveau(String niveau) {
         return formationDao.findByniveau(niveau);
    }
}
