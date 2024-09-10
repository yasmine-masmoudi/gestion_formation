package com.example.formation.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class EnseignementKeyDto {
    private Long formateurId;
    private Long matiereId;
    private Long instanceformationId;
}
