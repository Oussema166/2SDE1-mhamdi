package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;

/** Donnees recues pour creer ou modifier une equipe. */
public record EquipeRequest(Long id, String nom, String specialite, RefId entreprise) {

    public Equipe toEntity() {
        Equipe equipe = new Equipe();
        equipe.setId(id);
        equipe.setNom(nom);
        equipe.setSpecialite(specialite);
        if (entreprise != null && entreprise.id() != null) {
            Entreprise ref = new Entreprise();
            ref.setId(entreprise.id());
            equipe.setEntreprise(ref);
        }
        return equipe;
    }
}
