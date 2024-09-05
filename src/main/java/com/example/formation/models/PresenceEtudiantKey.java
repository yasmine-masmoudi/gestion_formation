package com.example.formation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class PresenceEtudiantKey {

    @Column(name = "seance_id")
    private Long seance_id;

    @Column(name="etudiant_id")
    private Long etudiant_id;

}
