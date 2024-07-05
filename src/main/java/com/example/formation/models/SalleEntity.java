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
public class SalleEntity implements Serializable {

    @Id
    @GeneratedValue(strategy= GenerationType.AUTO)
    private Long id;

    @Column(nullable = false)
    private int capacite;

    @Column(nullable = false)
    private boolean disponibilite;

    @OneToMany(mappedBy = "salle",fetch = FetchType.LAZY,cascade = CascadeType.ALL)
    private List<SeanceEntity> seances;


}
