package com.example.formation.models;

import jakarta.persistence.*;

import java.io.Serializable;

@Embeddable
public class EnseignementKey implements Serializable {

    @Column(name = "inst_formation_id")
    private Long inst_formation_id;

    @Column(name="formateur_id")
    private Long formateur_id;

    @Column(name="matiere_id")
    private Long matiere_id;


}

