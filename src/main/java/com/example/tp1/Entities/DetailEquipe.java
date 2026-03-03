package com.example.tp1.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Getter @Setter @AllArgsConstructor
@NoArgsConstructor @ToString

@Entity
@Table(name = "DetailEquipe")
public class DetailEquipe implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idDetailEquipe;
    private int salle;
    private String thematique;
    @OneToOne(mappedBy = "DetailEquipe")
    private Equipe Equipe;
}
