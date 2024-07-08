package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Date;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TrancheEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private double valeur;

    @Column
    private String type;

    @Column
    private String statut;

    @Column
    private Date date;

    @Column
    private Date date_creation;

    @Column
    private Date date_modification;

    @Column
    private Date date_archivage;

    @ManyToOne
    private InscriptionEntity inscription;

}
