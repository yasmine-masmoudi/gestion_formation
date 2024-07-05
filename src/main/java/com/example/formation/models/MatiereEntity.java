package com.example.formation.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Entity
@Table
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MatiereEntity implements Serializable {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private String nom;

    @OneToMany(mappedBy = "matiere",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<EnseignementEntity> enseignements;

    @ManyToMany
    @JoinTable(name="formation-matiere",joinColumns = @JoinColumn(name = "matiereId"),
            inverseJoinColumns = @JoinColumn(name = "formationId"))
    private List<FormationEntity> formations;

}
