//package com.example.formation.services.Impl;
//
//import com.example.formation.dao.PresenceEtudiantDao;
//import com.example.formation.dao.EtudiantDao;
//import com.example.formation.dao.SeanceDao;
//import com.example.formation.dto.PresenceEtudiantRequestDto;
//import com.example.formation.dto.PresenceEtudiantResponseDto;
//import com.example.formation.exceptions.EntityNotFoundException;
//import com.example.formation.models.PresenceEtudiantEntity;
//import com.example.formation.models.PresenceEtudiantKey;
//import com.example.formation.models.EtudiantEntity;
//import com.example.formation.models.SeanceEntity;
//import com.example.formation.services.fascade.PresenceEtudiantService;
//import org.modelmapper.ModelMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class PresenceEtudiantServiceImpl implements PresenceEtudiantService {
//
//    private final PresenceEtudiantDao presenceEtudiantDao;
//    private final EtudiantDao etudiantDao;
//    private final SeanceDao seanceDao;
//    private final ModelMapper modelMapper;
//
//    @Autowired
//    public PresenceEtudiantServiceImpl(PresenceEtudiantDao presenceEtudiantDao, EtudiantDao etudiantDao, SeanceDao seanceDao, ModelMapper modelMapper) {
//        this.presenceEtudiantDao = presenceEtudiantDao;
//        this.etudiantDao = etudiantDao;
//        this.seanceDao = seanceDao;
//        this.modelMapper = modelMapper;
//    }
//
//    @Override
//    public PresenceEtudiantResponseDto save(PresenceEtudiantRequestDto presenceEtudiantRequestDto) {
//        EtudiantEntity etudiant = etudiantDao.findById(presenceEtudiantRequestDto.getEtudiantId())
//                .orElseThrow(() -> new EntityNotFoundException("Etudiant not found with id " + presenceEtudiantRequestDto.getEtudiantId()));
//        SeanceEntity seance = seanceDao.findById(presenceEtudiantRequestDto.getSeanceId())
//                .orElseThrow(() -> new EntityNotFoundException("Seance not found with id " + presenceEtudiantRequestDto.getSeanceId()));
//
//        PresenceEtudiantEntity presenceEtudiantEntity = modelMapper.map(presenceEtudiantRequestDto, PresenceEtudiantEntity.class);
//
//        PresenceEtudiantKey id = new PresenceEtudiantKey(presenceEtudiantRequestDto.getSeanceId(), presenceEtudiantRequestDto.getEtudiantId());
//        presenceEtudiantEntity.setId(id);
//
//        presenceEtudiantEntity.setEtudiant(etudiant);
//        presenceEtudiantEntity.setSeance(seance);
//
//        PresenceEtudiantEntity saved = presenceEtudiantDao.save(presenceEtudiantEntity);
//
//        return convertToDto(saved);
//    }
//
//    @Override
//    public PresenceEtudiantResponseDto update(PresenceEtudiantRequestDto presenceEtudiantRequestDto, Long seanceId, Long etudiantId) {
//        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
//        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantDao.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Presence not found with id " + id));
//
//        presenceEtudiantEntity.setPresence(presenceEtudiantRequestDto.isPresence());
//
//        PresenceEtudiantEntity updated = presenceEtudiantDao.save(presenceEtudiantEntity);
//        return convertToDto(updated);
//    }
//
//    @Override
//    public void delete(Long seanceId, Long etudiantId) {
//        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
//        presenceEtudiantDao.deleteById(id);
//    }
//
//    @Override
//    public List<PresenceEtudiantResponseDto> findAll() {
//        return presenceEtudiantDao.findAll().stream()
//                .map(this::convertToDto)
//                .collect(Collectors.toList());
//    }
//
//    @Override
//    public PresenceEtudiantResponseDto findById(Long seanceId, Long etudiantId) {
//        PresenceEtudiantKey id = new PresenceEtudiantKey(seanceId, etudiantId);
//        PresenceEtudiantEntity presenceEtudiantEntity = presenceEtudiantDao.findById(id)
//                .orElseThrow(() -> new EntityNotFoundException("Presence not found with id " + id));
//
//        return convertToDto(presenceEtudiantEntity);
//    }
//
//    private PresenceEtudiantResponseDto convertToDto(PresenceEtudiantEntity entity) {
//        PresenceEtudiantResponseDto dto = modelMapper.map(entity, PresenceEtudiantResponseDto.class);
//        dto.setEtudiantNom(entity.getEtudiant().getNom());
//        dto.setEtudiantPrenom(entity.getEtudiant().getPrenom());
//        dto.setSeanceDebut(entity.getSeance().getDebut_seance().toString());
//        dto.setSeanceFin(entity.getSeance().getFin_seance().toString());
//        return dto;
//    }
//}
