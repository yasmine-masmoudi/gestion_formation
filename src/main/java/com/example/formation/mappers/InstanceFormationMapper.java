package com.example.formation.mappers;

import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.dto.InstanceFormationRequestDto;
import com.example.formation.dto.InstanceFormationResponseDto;
import com.example.formation.models.InstanceFormationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;
@Mapper(componentModel = "spring")
public interface InstanceFormationMapper {


    InstanceFormationMapper INSTANCE = Mappers.getMapper(InstanceFormationMapper.class);



    InstanceFormationResponseDto toResponseDto(InstanceFormationEntity entity);

    InstanceFormationEntity toEntity(InstanceFormationRequestDto requestDto);


    List<InstanceFormationResponseDto> toResponseDtoList();


    FormationResponseDTO updateEntityFromDto(InstanceFormationRequestDto requestDto, InstanceFormationEntity entity);
    @Mapping(target = "id", source = "id")
    InstanceFormationEntity toEntity(Long id);

    List<InstanceFormationEntity> toEntityList(List<Long> ids);
}
