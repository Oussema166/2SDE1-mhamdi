package tn.esprit.backend.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.EquipeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl service;

    private Equipe equipe(Long id) {
        Equipe e = new Equipe();
        e.setId(id);
        e.setNom("Equipe " + id);
        return e;
    }

    @Test
    void addEtUpdateSauvegardent() {
        Equipe e = equipe(1L);
        when(equipeRepository.save(e)).thenReturn(e);
        assertThat(service.addEquipe(e)).isSameAs(e);
        assertThat(service.updateEquipe(e)).isSameAs(e);
        verify(equipeRepository, times(2)).save(e);
    }

    @Test
    void lectureEtSuppression() {
        Equipe e = equipe(2L);
        when(equipeRepository.findById(2L)).thenReturn(Optional.of(e));
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        when(equipeRepository.findAll()).thenReturn(List.of(e));
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(e));
        assertThat(service.getEquipeById(2L)).isSameAs(e);
        assertThat(service.getEquipeById(99L)).isNull();
        assertThat(service.getAllEquipes()).containsExactly(e);
        assertThat(service.getEquipesByEntreprise(5L)).containsExactly(e);
        service.deleteEquipe(2L);
        verify(equipeRepository).deleteById(2L);
    }

    @Test
    void affectations() {
        Equipe e = equipe(3L);
        Entreprise ent = new Entreprise();
        ent.setId(7L);
        Projet p = new Projet();
        p.setId(8L);
        when(equipeRepository.findById(3L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(7L)).thenReturn(Optional.of(ent));
        when(projetRepository.findById(8L)).thenReturn(Optional.of(p));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
        assertThat(service.assignEquipeToEntreprise(3L, 7L).getEntreprise()).isSameAs(ent);
        assertThat(service.assignEquipeToProjet(3L, 8L).getProjets()).contains(p);
    }
}
