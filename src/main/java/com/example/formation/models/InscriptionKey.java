package com.example.formation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
@Embeddable
public class InscriptionKey  {

    @Column(name = "inst_formation_id")
    private Long inst_formation_id;

    @Column(name="etudiant_id")
    private Long etudiant_id;


    public InscriptionKey(Long instFormationId, Long etudiantId) {
    }
}
