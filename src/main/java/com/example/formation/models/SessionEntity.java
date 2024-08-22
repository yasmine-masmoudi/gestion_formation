package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private String debut;

    @Column
    private String fin;

    @Column
    private int nbreTotalFormation;

    @Column
    private int nbreTotalHeures;

    @Column
    private double prixTotalFormation;

    @Column
    private double somDepenses;

    @Column
    private String statut;

    @Column
    private String dateCreation;

    @Column
    private String dateModification;

    @Column
    private String dateArchivage;

    @OneToMany(mappedBy = "session",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<InstanceFormationEntity> instancesFormation;


}
