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
public class FormationEntity implements Serializable {
    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String titre;

    @Column
    private String niveau;

    @Column
    private  String description;

    @Column(nullable = false)
    private String statut;

    @Column(nullable = false)
    private Date date_creation;

    @Column(nullable = false)
    private Date date_modification;

    @Column(nullable = false)
    private Date date_archivage;

    @OneToMany(mappedBy = "formation",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<InstanceFormationEntity> instancesFormation;

    @ManyToMany
    @JoinTable(name="formation-matiere",joinColumns = @JoinColumn(name = "formationId"),
            inverseJoinColumns = @JoinColumn(name = "matiereId"))
    private List<MatiereEntity> matieres;


}
