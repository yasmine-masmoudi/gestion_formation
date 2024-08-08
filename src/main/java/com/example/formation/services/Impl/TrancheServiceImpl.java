//package com.example.formation.services.Impl;
//
//import com.example.formation.dao.TrancheDao;
//import com.example.formation.dao.InscriptionDao;
//import com.example.formation.dto.TrancheRequestDto;
//import com.example.formation.dto.TrancheResponseDto;
//import com.example.formation.exceptions.EntityNotFoundException;
//import com.example.formation.models.TrancheEntity;
//import com.example.formation.models.InscriptionEntity;
//import com.example.formation.services.fascade.TrancheService;
//import org.modelmapper.ModelMapper;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class TrancheServiceImpl implements TrancheService {
//
//    private final TrancheDao trancheDao;
//    private final InscriptionDao inscriptionDao;
//    private final ModelMapper modelMapper;
//
//    @Autowired
//    public TrancheServiceImpl(TrancheDao trancheDao, InscriptionDao inscriptionDao, ModelMapper modelMapper) {
//        this.trancheDao = trancheDao;
//        this.inscriptionDao = inscriptionDao;
//        this.modelMapper = modelMapper;
//    }
//
//    @Override
//    public TrancheResponseDto save(TrancheRequestDto trancheRequestDto) {
//        InscriptionEntity inscription = (InscriptionEntity) inscriptionDao.findById(trancheRequestDto.getInscriptionId())
//                .orElseThrow(() -> new EntityNotFoundException("Inscription not found with id " + trancheRequestDto.getInscriptionId()));
//
//        TrancheEntity trancheEntity = modelMapper.map(trancheRequestDto, TrancheEntity.class);
//        trancheEntity.setInscription(inscription);
//
//        TrancheEntity saved = trancheDao.save(trancheEntity);
//
//        return modelMapper.map(saved, TrancheResponseDto.class);
//    }
//
//    @Override
//    public TrancheResponseDto update(TrancheRequestDto trancheRequestDto, Long trancheId) {
//        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
//                .orElseThrow(() -> new EntityNotFoundException("Tranche not found with id " + trancheId));
//
//        modelMapper.map(trancheRequestDto, trancheEntity);
//
//        TrancheEntity updated = trancheDao.save(trancheEntity);
//
//        return modelMapper.map(updated, TrancheResponseDto.class);
//    }
//
//    @Override
//    public void delete(Long trancheId) {
//        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
//                .orElseThrow(() -> new EntityNotFoundException("Tranche not found with id " + trancheId));
//        trancheDao.delete(trancheEntity);
//    }
//
//    @Override
//    public TrancheResponseDto findById(Long trancheId) {
//        TrancheEntity trancheEntity = trancheDao.findById(trancheId)
//                .orElseThrow(() -> new EntityNotFoundException("Tranche not found with id " + trancheId));
//        return modelMapper.map(trancheEntity, TrancheResponseDto.class);
//    }
//
//    @Override
//    public List<TrancheResponseDto> findAll() {
//        return trancheDao.findAll().stream()
//                .map(tranche -> modelMapper.map(tranche, TrancheResponseDto.class))
//                .collect(Collectors.toList());
//    }
//}
