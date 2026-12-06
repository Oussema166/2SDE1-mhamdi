package tn.esprit.backend.dto;

import java.time.LocalDate;
import tn.esprit.backend.entity.ProjetDetaille;

/** Donnees recues pour creer ou modifier un projet detaille (l'affectation a un projet passe par /assign-projet). */
public record ProjetDetailleRequest(Long id, String description, String technologie,
                                    Double coutProvisoire, LocalDate dateDebut) {

    public ProjetDetaille toEntity() {
        ProjetDetaille projetDetaille = new ProjetDetaille();
        projetDetaille.setId(id);
        projetDetaille.setDescription(description);
        projetDetaille.setTechnologie(technologie);
        projetDetaille.setCoutProvisoire(coutProvisoire);
        projetDetaille.setDateDebut(dateDebut);
        return projetDetaille;
    }
}
