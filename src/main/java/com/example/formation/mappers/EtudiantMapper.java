package com.example.formation.mappers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.models.EtudiantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface EtudiantMapper {

    EtudiantEntity toEntity(EtudiantRequestDto dto);

    EtudiantResponseDto toDto(EtudiantEntity entity);

    void updateEntityFromDto(EtudiantRequestDto dto, @MappingTarget EtudiantEntity entity);
}
