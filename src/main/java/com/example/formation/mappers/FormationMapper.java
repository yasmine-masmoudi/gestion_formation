package com.example.formation.mappers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.models.FormationEntity;
import com.example.formation.models.InstanceFormationEntity;
import com.example.formation.models.MatiereEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface FormationMapper {

    FormationMapper INSTANCE = Mappers.getMapper(FormationMapper.class);


    FormationEntity toEntity(FormationRequestDto dto);


    FormationResponseDTO toResponseDto(FormationEntity entity);

    void updateFormationFromDto(FormationRequestDto dto, @MappingTarget FormationEntity entity);



    List<FormationResponseDTO> toResponseDtoList(List<FormationEntity> formationEntities);
}
