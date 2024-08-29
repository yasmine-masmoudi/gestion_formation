package com.example.formation.mappers;

import com.example.formation.dto.MatiereRequestDto;
import com.example.formation.dto.MatiereResponseDto;
import com.example.formation.models.MatiereEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

//@Mapper(componentModel = "spring", uses = {FormationMapper.class, EseignementMapper.class})
public interface MatiereMapper {

    MatiereMapper INSTANCE = Mappers.getMapper(MatiereMapper.class);


    @Mapping(target = "formations", source = "formationIds")
    @Mapping(target = "enseignements", source = "enseignementIds")  // Correction ici
    MatiereEntity toEntity(MatiereRequestDto matiereRequestDTO);

    MatiereEntity toEntity(Long id);

    List<MatiereEntity> toEntityList(List<Long> ids);

    MatiereResponseDto toResponseDto(MatiereEntity entity);

    List<MatiereResponseDto> toResponseDtoList(List<MatiereEntity> entities);

    void updateFormationFromDto(MatiereRequestDto dto, @MappingTarget MatiereEntity entity);
}
