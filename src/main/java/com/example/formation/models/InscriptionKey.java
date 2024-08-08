package com.example.formation.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class InscriptionKey implements Serializable {

    @Column(name = "inst_formation_id")
    private Long inst_formation_id;

    @Column(name = "etudiant_id")
    private Long etudiant_id;


}
