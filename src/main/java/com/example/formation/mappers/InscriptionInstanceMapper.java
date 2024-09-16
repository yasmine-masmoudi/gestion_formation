package com.example.formation.mappers;

import com.example.formation.dto.InscriptionInstanceDto;
import com.example.formation.models.InscriptionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InscriptionInstanceMapper {

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    @Mapping(source = "montantComplet", target = "montantComplet")
    @Mapping(source = "som_tranches", target = "somTranches")
    @Mapping(source = "etudiant.nom", target = "nomEtudiant")
    @Mapping(source = "etudiant.prenom", target = "prenomEtudiant")
    InscriptionInstanceDto toDto(InscriptionEntity inscriptionEntity);
}
