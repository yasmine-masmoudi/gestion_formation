package com.example.formation.mappers;

import com.example.formation.dto.FormationRequestDto;
import com.example.formation.dto.FormationResponseDTO;
import com.example.formation.models.FormationEntity;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper
public interface FormationMapper {
    FormationMapper INSTANCE = Mappers.getMapper(FormationMapper.class);

    FormationEntity toEntity(FormationRequestDto dto);

    FormationResponseDTO toResponseDto(FormationEntity entity);

    List<FormationResponseDTO> toResponseDtoList(List<FormationEntity> entities);
}


