package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;

import java.io.Serializable;
import java.util.List;
@Data
@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class EnseignementEntity implements Serializable {

    @EmbeddedId
    private EnseignementKey id;
    @Column
    private int nbre_heures;

    @Column
    private double prix_heures;

    @Column
    private String statut ="actif";

    @Column
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;



    @ManyToOne
    @MapsId("inst_formation_id")
    @JoinColumn(name = "inst_formation_id")
    private  InstanceFormationEntity instanceFormation;

    @ManyToOne()
    @MapsId("formateur_id")
    @JoinColumn(name = "formateur_id")
    private FormateurEntity formateur;

    @ManyToOne()
    @MapsId("matiere_id")
    @JoinColumn(name = "matiere_id")
    private MatiereEntity matiere;



    @OneToMany(mappedBy = "enseignement",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<CreditEntity> credits;


}
