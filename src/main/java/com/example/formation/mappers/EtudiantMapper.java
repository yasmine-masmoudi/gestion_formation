package com.example.formation.mappers;

import com.example.formation.dto.EtudiantRequestDto;
import com.example.formation.dto.EtudiantResponseDto;
import com.example.formation.models.EtudiantEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface EtudiantMapper {
    EtudiantMapper INSTANCE = Mappers.getMapper(EtudiantMapper.class);

    @Mapping(target = "date_creation", ignore = true)
    @Mapping(target = "date_modification", ignore = true)
    @Mapping(target = "date_archivage", ignore = true)
    EtudiantEntity toEntity(EtudiantRequestDto dto);

    EtudiantResponseDto toResponseDto(EtudiantEntity entity);
    EtudiantRequestDto toRequestDto(EtudiantEntity entity);
}
