package tn.esprit.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

class EntrepriseEtProjetServiceTest {

    @Test
    void entrepriseService() {
        EntrepriseRepository repo = mock(EntrepriseRepository.class);
        EntrepriseServiceImpl service = new EntrepriseServiceImpl(repo);
        Entreprise e = new Entreprise();
        e.setId(1L);
        when(repo.save(e)).thenReturn(e);
        when(repo.findById(1L)).thenReturn(Optional.of(e));
        when(repo.findAll()).thenReturn(List.of(e));
        assertThat(service.addEntreprise(e)).isSameAs(e);
        assertThat(service.updateEntreprise(e)).isSameAs(e);
        assertThat(service.getEntrepriseById(1L)).isSameAs(e);
        assertThat(service.getAllEntreprises()).containsExactly(e);
        service.deleteEntreprise(1L);
        verify(repo).deleteById(1L);
    }

    @Test
    void projetService() {
        ProjetRepository repo = mock(ProjetRepository.class);
        ProjetServiceImpl service = new ProjetServiceImpl(repo);
        Projet p = new Projet();
        p.setId(1L);
        when(repo.save(p)).thenReturn(p);
        when(repo.findById(1L)).thenReturn(Optional.of(p));
        when(repo.findAll()).thenReturn(List.of(p));
        assertThat(service.addProjet(p)).isSameAs(p);
        assertThat(service.updateProjet(p)).isSameAs(p);
        assertThat(service.getProjetById(1L)).isSameAs(p);
        assertThat(service.getAllProjets()).containsExactly(p);
        service.deleteProjet(1L);
        verify(repo).deleteById(1L);
    }
}
