package com.example.formation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;

@Embeddable
public class PresenceEtudiantKey implements Serializable {

    @Column(name = "seance_id")
    private Long seance_id;

    @Column(name="etudiant_id")
    private Long etudiant_id;

}
