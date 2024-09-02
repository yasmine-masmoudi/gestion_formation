package com.example.formation.mappers;

import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.InstanceFormationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {FormationMapper.class})
public interface InstanceFormationMapper {

    InstanceFormationMapper INSTANCE = Mappers.getMapper(InstanceFormationMapper.class);
    @Mapping(source = "formation", target = "formation")

    InstanceFormationResponseDto toResponseDto(InstanceFormationEntity entity);


    @Mapping(source = "formationId", target = "formation.id")
    InstanceFormationEntity toEntity(InstanceFormationRequestDto requestDto);


    List<InstanceFormationResponseDto> toResponseDtoList(List<InstanceFormationEntity> entities);


    void updateEntityFromDto(InstanceFormationRequestDto requestDto, @MappingTarget InstanceFormationEntity entity);



    InstanceFormationEntity toEntity(Long id);


    List<InstanceFormationEntity> toEntityList(List<Long> ids);
}
