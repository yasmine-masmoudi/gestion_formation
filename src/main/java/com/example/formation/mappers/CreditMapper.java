package com.example.formation.mappers;
import com.example.formation.dto.CreditRequestDto;
import com.example.formation.dto.CreditResponseDto;
import com.example.formation.models.CreditEntity;
import com.example.formation.models.EnseignementEntity;
import com.example.formation.models.EnseignementKey;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import org.mapstruct.factory.Mappers;

@Mapper
public interface CreditMapper {

    CreditMapper INSTANCE = Mappers.getMapper(CreditMapper.class);
    // Mapping CreditRequestDto to CreditEntity
    @Mappings({
            @Mapping(source = "montantComplet", target = "montant_complet"),
            @Mapping(source = "type", target = "type"),
            @Mapping(source = "avance", target = "avance"),
            @Mapping(source = "estPaye", target = "estPaye"),
            @Mapping(source = "enseignementId", target = "enseignement.id") // Map enseignementId to EnseignementKey
    })
    CreditEntity toEntity(CreditRequestDto creditRequestDto);

    // Mapping CreditEntity to CreditResponseDto
    @Mappings({
            @Mapping(source = "montant_complet", target = "montantComplet"),
            @Mapping(source = "type", target = "type"),
            @Mapping(source = "statut", target = "statut"),
            @Mapping(source = "avance", target = "avance"),
            @Mapping(source = "estPaye", target = "estPaye"),
            @Mapping(source = "date_creation", target = "dateCreation"),
            @Mapping(source = "date_modification", target = "dateModification"),
            @Mapping(source = "date_archivage", target = "dateArchivage"),
            @Mapping(source = "enseignement", target = "enseignement") // Map EnseignementEntity to EnseignementResponseDto
    })
    CreditResponseDto toDto(CreditEntity creditEntity); // You can name it toDto or toResponseDto

    // Mapping for updating CreditEntity from CreditRequestDto
    @Mappings({
            @Mapping(source = "montantComplet", target = "montant_complet"),
            @Mapping(source = "type", target = "type"),
            @Mapping(source = "avance", target = "avance"),
            @Mapping(source = "estPaye", target = "estPaye"),
            @Mapping(source = "enseignementId", target = "enseignement.id") // Update enseignement ID
    })
    void updateEntityFromDto(CreditRequestDto creditRequestDto, @MappingTarget CreditEntity creditEntity);

    // Custom mapping method to map enseignementId (Long) to EnseignementKey
    default EnseignementKey map(Long enseignementId) {
        if (enseignementId == null) {
            return null;
        }
        EnseignementKey key = new EnseignementKey();
        key.setInst_formation_id(enseignementId);
        return key;
    }

    // Custom method to map CreditRequestDto to EnseignementEntity if needed
    default EnseignementEntity mapToEnseignementEntity(Long enseignementId) {
        if (enseignementId == null) {
            return null;
        }
        EnseignementEntity enseignement = new EnseignementEntity();
        enseignement.setId(map(enseignementId)); // Map enseignementId to EnseignementKey
        return enseignement;
    }}