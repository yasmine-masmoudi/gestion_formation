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
public class EtudiantEntity {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column
    private String nom;

    @Column
    private  String prenom;

    @Column
    private String num_tel;

    @Column
    private  String email;

    @Column
    private String statut ="actif";

    @Temporal(TemporalType.TIMESTAMP)
    @Column
    private Date date_creation;

    @Temporal(TemporalType.TIMESTAMP)
    @Column
    private Date date_modification;

    @Temporal(TemporalType.TIMESTAMP)
    @Column
    private Date date_archivage;

    @OneToMany(mappedBy = "etudiant",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<PresenceEtudiantEntity> presencesEtudiants;
    @OneToMany(mappedBy = "etudiant",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
   private List<InscriptionEntity> inscriptions;
}
