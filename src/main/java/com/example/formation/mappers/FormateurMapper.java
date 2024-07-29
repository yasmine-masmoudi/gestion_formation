package com.example.formation.mappers;

import com.example.formation.dto.FormateurRequestDto;
import com.example.formation.dto.FormateurResponseDto;
import com.example.formation.models.FormateurEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper
public interface FormateurMapper {

    FormateurMapper INSTANCE = Mappers.getMapper(FormateurMapper.class);

   @Mapping(source = "id", target = "id") // Assurez-vous que `id` existe dans les deux classes
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "num_tel", target = "num_tel")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "specialité", target = "specialité")
    @Mapping(source = "statut", target = "statut")
    @Mapping(source = "date_creation", target = "date_creation")
    @Mapping(source = "date_modification", target = "date_modification")
    @Mapping(source = "date_archivage", target = "date_archivage")
    FormateurResponseDto toFormateurResponseDto(FormateurEntity formateurEntity);

    @Mapping(source = "id", target = "id") // Assurez-vous que `id` existe dans les deux classes
    @Mapping(source = "nom", target = "nom")
    @Mapping(source = "prenom", target = "prenom")
    @Mapping(source = "num_tel", target = "num_tel")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "specialité", target = "specialité")
    FormateurEntity toFormateurEntity(FormateurRequestDto formateurRequestDto);

    @Mapping(target = "id", ignore = true) // Ignore `id` during update
    FormateurEntity updateFormateurEntityFromDto(FormateurRequestDto dto, FormateurEntity entity);
}
