package com.example.formation.mappers;

import com.example.formation.dto.InscriptionEtudiantDto;
import com.example.formation.models.InscriptionEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InscriptionEtudiantMapper {

    @Mapping(source = "id.inst_formation_id", target = "instFormationId")
    @Mapping(source = "id.etudiant_id", target = "etudiantId")
    @Mapping(source = "montantComplet", target = "montantComplet")
    @Mapping(source = "som_tranches", target = "somTranches")
    @Mapping(source = "instanceFormation.formation.titre", target = "nomFormation")
    @Mapping(source = "instanceFormation.prix", target = "prixFormation")
    @Mapping(source = "instanceFormation.debut", target = "debutFormation")
    @Mapping(source = "instanceFormation.fin", target = "finFormation")
    InscriptionEtudiantDto toDto(InscriptionEntity inscriptionEntity);
}
