package com.example.formation.mappers;

import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.InscriptionInstanceDto;
import com.example.formation.dto.InscriptionRequestDto;
import com.example.formation.models.InscriptionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InscriptionMapper {

    @Mapping(source = "instFormationId", target = "id.inst_formation_id")
    @Mapping(source = "etudiantId", target = "id.etudiant_id")
    InscriptionEntity toEntity(InscriptionRequestDto inscriptionRequestDto);

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    InscriptionEtudiantDto toEtudiantDto(InscriptionEntity inscriptionEntity);

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    InscriptionInstanceDto toInstanceDto(InscriptionEntity inscriptionEntity);
}
