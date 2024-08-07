package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresenceParSeanceDto {
    private Long etudiantId;
    private String etudiantNom;
    private String etudiantPrenom;
    private boolean presence;
    private String seanceTitle;
    private String seanceDate;
    private String seanceStart;
    private String seanceEnd;
}
