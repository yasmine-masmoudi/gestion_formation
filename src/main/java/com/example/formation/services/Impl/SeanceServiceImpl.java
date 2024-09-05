package com.example.formation.services.Impl;

import com.example.formation.dao.SeanceDao;
import com.example.formation.dto.SeanceRequestDto;
import com.example.formation.dto.SeanceResponseDto;
import com.example.formation.mappers.SeanceMapper;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.SeanceEntity;
import com.example.formation.services.fascade.SeanceService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
public class SeanceServiceImpl implements SeanceService {
    private SeanceDao seanceDao;
    private SeanceMapper seancemapper;
    public SeanceServiceImpl(SeanceDao seanceDao) {
        this.seanceDao = seanceDao;
        this.seancemapper = SeanceMapper.INSTANCE;
    }

    @Override
    public SeanceEntity save(SeanceRequestDto seance) {
        SeanceEntity exsit=seancemapper.toEntity(seance);

        return seanceDao.save(exsit);
    }



    @Override
    public SeanceResponseDto findSeanceById(Long id) {
        SeanceEntity seance=seanceDao.findById(id).
                orElseThrow(() -> new EntityNotFoundException("formation not found with id " + id));
        return seancemapper.toResponse(seance);
    }

    @Override
    public List<SeanceResponseDto> findAllSeances() {
        List<SeanceEntity> SeanceEntities = seanceDao.findAll();
        return seancemapper.toResponseDtoList(SeanceEntities);
    }

    @Override
    public SeanceResponseDto updateSeance(Long id, SeanceRequestDto seance) {
       return null;
    }

    @Override
    public List<SeanceResponseDto> findSeancesByStatut(String statut) {
        List<SeanceEntity> seance=seanceDao.findSeanceByStatut(statut);
        return (List<SeanceResponseDto>) seancemapper.toResponseDtoList(seance);
    }

    @Override
    public Optional<SeanceEntity> findById(Long id) {
        return seanceDao.findById(id); // Utilisation de la méthode fournie par JpaRepository
    }
}
