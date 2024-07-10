package com.example.formation.services.fascade;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;

import java.util.List;

public interface EtudiantService {

    EtudiantResponseDto save(EtudiantRequestDto clientRequestDto);

    EtudiantResponseDto findByIdByNom(String nom);

    void delete(Integer id);

    EtudiantResponseDto findById(Integer id);

    EtudiantResponseDto update(EtudiantRequestDto clientRequestDto,Integer id);

    List<EtudiantResponseDto> findAll();
}
