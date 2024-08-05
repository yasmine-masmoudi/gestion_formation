package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionEntity {

    @EmbeddedId
    private InscriptionKey id;

    @Column
    private boolean montantComplet;

    @Column
    private double som_tranches;

    @Column
    private String statut ="actif";

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;


    @ManyToOne()
    @MapsId("etudiant_id")
    @JoinColumn(name = "etudiant_id")
    private EtudiantEntity etudiant;

    @ManyToOne()
    @MapsId("inst_formation_id")
    @JoinColumn(name = "inst_formation_id")
    private InstanceFormationEntity instanceFormation;

    @OneToMany(mappedBy = "inscription",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<TrancheEntity> tranches;



}
