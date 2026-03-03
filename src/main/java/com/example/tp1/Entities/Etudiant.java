package com.example.tp1.Entities;
import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;
import java.util.Set;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor @ToString

@Entity @Table(name = "Etudiant")
public class Etudiant implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue ( strategy = GenerationType.IDENTITY)
    @Column ( name = "idEtudiant" )
    private Long idEtudiant;
    private String prenomE;
    private String nomE;
    @Enumerated(EnumType.STRING)
    private Option option;
    @ManyToOne
    private Departement departement;
    @ManyToMany
    private Set<Equipe> equipes;
    @OneToMany
    private Set<Contrat> contracts;
}
