package com.example.formation.mappers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.models.FormationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {InstanceFormationMapper.class,MatiereMapper.class})
public interface FormationMapper {
    FormationMapper INSTANCE = Mappers.getMapper(FormationMapper.class);
    @Mapping(target = "instancesFormation", source = "instancesFormation")
    @Mapping(target = "matieres", source = "matieres")
    FormationEntity toEntity(FormationRequestDto dto);

    FormationResponseDTO toResponseDto(FormationEntity entity);

    List<FormationResponseDTO> toResponseDtoList(List<FormationEntity> entities);
    void updateFormationFromDto(FormationRequestDto dto, @MappingTarget FormationEntity entity);

}


