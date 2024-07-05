package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class InscriptionEntity implements Serializable {

    @EmbeddedId
    private InscriptionKey id;

    @Column(nullable = false)
    private Date date_inscri;

    @Column(nullable = false)
    private double montant_complet;

    @Column(nullable = false)
    private double som_tranches;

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
