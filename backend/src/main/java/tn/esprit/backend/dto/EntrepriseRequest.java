package tn.esprit.backend.dto;

import tn.esprit.backend.entity.Entreprise;

/** Donnees recues pour creer ou modifier une entreprise (regle SonarQube S4684 : pas d'entite JPA en entree). */
public record EntrepriseRequest(Long id, String nom, String adresse) {

    public Entreprise toEntity() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(id);
        entreprise.setNom(nom);
        entreprise.setAdresse(adresse);
        return entreprise;
    }
}
