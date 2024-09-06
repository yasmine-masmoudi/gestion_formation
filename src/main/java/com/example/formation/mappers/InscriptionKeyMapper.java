package com.example.formation.mappers;

import com.example.formation.dto.InscriptionKeyDto;
import com.example.formation.models.InscriptionKey;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface InscriptionKeyMapper {

    InscriptionKeyDto toDto(InscriptionKey key);

    InscriptionKey toEntity(InscriptionKeyDto dto);
}
