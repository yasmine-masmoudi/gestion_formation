package com.example.formation.mappers;

import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.dto.InscriptionInstanceDto;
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
    @Mapping(source = "dateArchivage", target = "date_archivage")
    InscriptionEntity toEntity(InscriptionRequestDto inscriptionRequestDto);

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    @Mapping(source = "montantComplet", target = "montantComplet")
    @Mapping(source = "som_tranches", target = "somTranches")
    @Mapping(source = "etudiant.nom", target = "nomEtudiant")
    @Mapping(source = "etudiant.prenom", target = "prenomEtudiant")
    InscriptionInstanceDto toInstanceDto(InscriptionEntity inscriptionEntity);

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    @Mapping(source = "montantComplet", target = "montantComplet")
    @Mapping(source = "som_tranches", target = "somTranches")
    @Mapping(source = "instanceFormation.formation.titre", target = "nomFormation")
    @Mapping(source = "instanceFormation.prix", target = "prixFormation")
    @Mapping(source = "instanceFormation.debut", target = "debutFormation")
    @Mapping(source = "instanceFormation.fin", target = "finFormation")
    InscriptionEtudiantDto toEtudiantDto(InscriptionEntity inscriptionEntity);

    @Mapping(target = "id.inst_formation_id", source = "inscriptionRequestDto.instFormationId")
    @Mapping(target = "id.etudiant_id", source = "inscriptionRequestDto.etudiantId")
    @Mapping(target = "montantComplet", source = "inscriptionRequestDto.montantComplet")
    @Mapping(target = "som_tranches", source = "inscriptionRequestDto.somTranches")
    @Mapping(target = "date_creation", source = "inscriptionRequestDto.dateCreation")
    @Mapping(target = "date_modification", source = "inscriptionRequestDto.dateModification")
    @Mapping(target = "date_archivage", source = "inscriptionRequestDto.dateArchivage")
    void updateEntityFromDto(InscriptionRequestDto inscriptionRequestDto, @MappingTarget InscriptionEntity inscriptionEntity);
}
