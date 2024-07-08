package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreditEntity{

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @Column
    private double montant_complé;

    @Column
    private String type;

    @Column
    private String statut;

    @Column
    private double avance;

    @Column
    private Date date_creation;

    @Column
    private Date date_modification;

    @Column
    private Date date_archivage;

    @ManyToOne
    private EnseignementEntity enseignement;
}
