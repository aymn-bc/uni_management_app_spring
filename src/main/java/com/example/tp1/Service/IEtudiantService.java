package com.example.tp1.Service;

import com.example.tp1.Entities.Etudiant;

import java.util.List;
import java.util.Optional;

public interface IEtudiantService {
    public List<Etudiant> findAll();
    public Optional<Etudiant> findById(Long id);
    public void update(Etudiant etudiant, Long id);
    public void delete(Etudiant etudiant);

}
