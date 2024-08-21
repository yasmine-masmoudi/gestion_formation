package com.example.formation.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PresenceParEtudiantDto {
    private Long seanceId;
    private String seanceTitle;
    private String seanceDate;
    private String seanceStart;
    private String seanceEnd;
    private boolean presence;
}
