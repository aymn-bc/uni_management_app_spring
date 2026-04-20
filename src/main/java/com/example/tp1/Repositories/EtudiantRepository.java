package com.example.tp1.Repositories;

import com.example.tp1.Entities.Etudiant;
import com.example.tp1.Entities.Universite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
