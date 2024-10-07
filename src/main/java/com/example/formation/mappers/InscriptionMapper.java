package com.example.formation.mappers;

import com.example.formation.dto.InscriptionRequestDto;
import com.example.formation.models.InscriptionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface InscriptionMapper {

    @Mapping(source = "instFormationId", target = "id.inst_formation_id")
    @Mapping(source = "etudiantId", target = "id.etudiant_id")
    @Mapping(source = "montantComplet", target = "montantComplet")
    @Mapping(source = "somTranches", target = "som_tranches")
    @Mapping(source = "dateCreation", target = "date_creation")
    @Mapping(source = "dateModification", target = "date_modification")
//    @Mapping(source = "dateArchivage", target = "date_archivage")
    InscriptionEntity toEntity(InscriptionRequestDto inscriptionRequestDto);

    @Mapping(target = "id.inst_formation_id", source = "inscriptionRequestDto.instFormationId")
    @Mapping(target = "id.etudiant_id", source = "inscriptionRequestDto.etudiantId")
    @Mapping(target = "montantComplet", source = "inscriptionRequestDto.montantComplet")
    @Mapping(target = "som_tranches", source = "inscriptionRequestDto.somTranches")
    @Mapping(target = "date_creation", source = "inscriptionRequestDto.dateCreation")
    @Mapping(target = "date_modification", source = "inscriptionRequestDto.dateModification")
//    @Mapping(target = "date_archivage", source = "inscriptionRequestDto.dateArchivage")
    void updateEntityFromDto(InscriptionRequestDto inscriptionRequestDto, @MappingTarget InscriptionEntity inscriptionEntity);
}
