package com.example.tp1.Entities;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString

@Entity
@Table(name = "Universite")
public class Universite implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="idUniv")
    private int idUniv;
    private String nomUniv;
    @ManyToOne( cascade = CascadeType.ALL)
    private Departement departement;
}
