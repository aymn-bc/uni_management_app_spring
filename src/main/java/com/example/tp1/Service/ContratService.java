package com.example.tp1.Service;

import com.example.tp1.Entities.Contrat;
import com.example.tp1.Repositories.ContratRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContratService implements IContratRepository {
    @Autowired
    ContratRepository contratRepository;

    public List<Contrat> findAll() {
        return contratRepository.findAll();
    }
    public Optional<Contrat> findById(Long id) {
        return contratRepository.findById(id);
    }
    public void update(Contrat contrat, Long id){
        Optional<Contrat> e = contratRepository.findById(id);
        if (e.isPresent()) {
            Contrat et = e.get();
            et.setEtudiant(contrat.getEtudiant());
            et.setMontantContrat(contrat.getMontantContrat());
            et.setSpecialite(contrat.getSpecialite());
            et.setDateDebutContrat(contrat.getDateDebutContrat());
            et.setDateFinContrat(contrat.getDateFinContrat());
            contratRepository.save(et);
        }
    }
    public void delete(Contrat etudiant) {
        contratRepository.delete(etudiant);
    }
}
