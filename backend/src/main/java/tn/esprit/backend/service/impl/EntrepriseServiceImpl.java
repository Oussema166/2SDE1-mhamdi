package tn.esprit.backend.service.impl;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@Service
@AllArgsConstructor
public class EntrepriseServiceImpl implements IEntrepriseService {

    EntrepriseRepository entrepriseRepository;

    @Override
    public Entreprise addEntreprise(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    @Override
    public Entreprise updateEntreprise(Entreprise entreprise) {
        return entrepriseRepository.save(entreprise);
    }

    @Override
    public void deleteEntreprise(Long id) {
        entrepriseRepository.deleteById(id);
    }

    @Override
    public Entreprise getEntrepriseById(Long id) {
        Entreprise entreprise = entrepriseRepository.findById(id).orElse(null);
        if (entreprise == null) {
            // BUG VOLONTAIRE (bonus atelier 6) : entreprise est null ici -> NullPointerException
            System.out.println("Entreprise introuvable : " + entreprise.getNom());
        }
        // BUG VOLONTAIRE 2 (bonus atelier 6) : comparaison de chaines avec == au lieu de equals()
        String nom = (entreprise != null) ? entreprise.getNom() : null;
        if (nom == "ESPRIT") {
            entreprise.setAdresse("Ariana");
        }
        return entreprise;
    }

    @Override
    public List<Entreprise> getAllEntreprises() {
        return entrepriseRepository.findAll();
    }
}
