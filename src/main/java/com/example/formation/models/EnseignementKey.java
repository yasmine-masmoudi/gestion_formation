package com.example.formation.models;

import jakarta.persistence.*;
import lombok.Data;

import java.io.Serializable;
@Data
@Embeddable
public class EnseignementKey  {

    @Column(name = "inst_formation_id")
    private Long inst_formation_id;

    @Column(name="formateur_id")
    private Long formateur_id;

    @Column(name="matiere_id")
    private Long matiere_id;


}

