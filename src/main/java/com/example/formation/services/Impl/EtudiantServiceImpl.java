package com.example.formation.services.Impl;

import com.example.formation.dao.EtudiantDao;
import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.services.fascade.EtudiantService;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EtudiantServiceImpl implements EtudiantService {

    private final EtudiantDao etudiantDao;
    //private final ModelMapper modelMapper;

    public EtudiantServiceImpl(EtudiantDao etudiantDao) {
        this.etudiantDao = etudiantDao;

    }

    @Override
    public EtudiantResponseDto save(EtudiantRequestDto clientRequestDto) {
        return null;
    }

    @Override
    public EtudiantResponseDto findByIdByNom(String nom) {
        return null;
    }

    @Override
    public void delete(Integer id) {

    }

    @Override
    public EtudiantResponseDto findById(Integer id) {
        return null;
    }

    @Override
    public EtudiantResponseDto update(EtudiantRequestDto clientRequestDto, Integer id) {
        return null;
    }

    @Override
    public List<EtudiantResponseDto> findAll() {
        return List.of();
    }
}
