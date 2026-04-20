package com.example.tp1.Service;

import com.example.tp1.Entities.Etudiant;
import com.example.tp1.Repositories.EtudiantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EtudiantService implements IEtudiantService {
    @Autowired
    EtudiantRepository etudiantRepository;

    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }
    public Optional<Etudiant> findById(Long id) {
        return etudiantRepository.findById(id);
    }
    public void update(Etudiant etudiant, Long id){
        Optional<Etudiant> e = etudiantRepository.findById(id);
        if (e.isPresent()) {
            Etudiant et = e.get();
            et.setContracts(etudiant.getContracts());
            et.setOption(etudiant.getOption());
            et.setDepartement(etudiant.getDepartement());
            et.setContracts(etudiant.getContracts());
            et.setNomE(etudiant.getNomE());
            et.setPrenomE(etudiant.getPrenomE());
            etudiantRepository.save(et);
        }
    }
    public void delete(Etudiant etudiant) {
        etudiantRepository.delete(etudiant);
    }
}
