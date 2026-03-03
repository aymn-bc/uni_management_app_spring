package com.example.tp1.Entities;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString
@Entity @Table(name = "Departement")
public class Departement implements Serializable {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name="idInteger")
    private int idInteger;
    private String nomDepart;
    @ManyToOne( cascade = CascadeType.ALL)
    private Universite universite;
    @OneToMany
    private Etudiant etudiant;
}
