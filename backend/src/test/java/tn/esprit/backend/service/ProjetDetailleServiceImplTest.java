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
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock ProjetDetailleRepository projetDetailleRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetDetailleServiceImpl service;

    @Test
    void crudComplet() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        when(projetDetailleRepository.save(pd)).thenReturn(pd);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetDetailleRepository.findAll()).thenReturn(List.of(pd));
        when(projetDetailleRepository.findByProjetId(4L)).thenReturn(List.of(pd));
        assertThat(service.addProjetDetaille(pd)).isSameAs(pd);
        assertThat(service.updateProjetDetaille(pd)).isSameAs(pd);
        assertThat(service.getProjetDetailleById(1L)).isSameAs(pd);
        assertThat(service.getAllProjetsDetailles()).containsExactly(pd);
        assertThat(service.getProjetDetaillesByProjet(4L)).containsExactly(pd);
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void affectationAUnProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet p = new Projet();
        p.setId(4L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(4L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenAnswer(i -> i.getArgument(0));
        assertThat(service.assignProjetDetailleToProjet(1L, 4L).getProjet()).isSameAs(p);
    }
}
