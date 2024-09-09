package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private String numTel;

    @Column
    private  String email;

    @Column
    private String statut ="actif";


    @Column(name = "date_creation")
    private String date_creation;

    @Column
    private String date_modification;

    @Column
    private String date_archivage;

    @OneToMany(mappedBy = "etudiant",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
    private List<PresenceEtudiantEntity> presencesEtudiants;

    @OneToMany(mappedBy = "etudiant",fetch = FetchType.EAGER,cascade = CascadeType.ALL)
   private List<InscriptionEntity> inscriptions;

}
