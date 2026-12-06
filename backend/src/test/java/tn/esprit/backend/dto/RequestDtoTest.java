package tn.esprit.backend.dto;

import static org.assertj.core.api.Assertions.assertThat;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.ProjetDetaille;

class RequestDtoTest {

    @Test
    void conversionsVersEntites() {
        assertThat(new EntrepriseRequest(1L, "ESPRIT", "Ariana").toEntity().getNom()).isEqualTo("ESPRIT");
        assertThat(new ProjetRequest(2L, "DevOps").toEntity().getSujet()).isEqualTo("DevOps");

        Equipe avecEntreprise = new EquipeRequest(3L, "Dev", "Java", new RefId(9L)).toEntity();
        assertThat(avecEntreprise.getEntreprise().getId()).isEqualTo(9L);
        assertThat(new EquipeRequest(3L, "Dev", "Java", null).toEntity().getEntreprise()).isNull();
        assertThat(new EquipeRequest(3L, "Dev", "Java", new RefId(null)).toEntity().getEntreprise()).isNull();

        ProjetDetaille pd = new ProjetDetailleRequest(4L, "desc", "Angular", 1500.0, LocalDate.of(2026, 12, 1)).toEntity();
        assertThat(pd.getTechnologie()).isEqualTo("Angular");
        assertThat(pd.getCoutProvisoire()).isEqualTo(1500.0);
        assertThat(pd.getDateDebut()).isEqualTo(LocalDate.of(2026, 12, 1));
    }
}
