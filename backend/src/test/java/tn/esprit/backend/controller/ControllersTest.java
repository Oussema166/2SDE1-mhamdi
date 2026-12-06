package tn.esprit.backend.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;

class ControllersTest {

    private static final String JSON = MediaType.APPLICATION_JSON_VALUE;

    @Test
    void entrepriseController() throws Exception {
        IEntrepriseService s = mock(IEntrepriseService.class);
        Entreprise e = Entreprise.builder().id(1L).nom("ESPRIT").adresse("Ariana").build();
        when(s.addEntreprise(any())).thenReturn(e);
        when(s.updateEntreprise(any())).thenReturn(e);
        when(s.getEntrepriseById(1L)).thenReturn(e);
        when(s.getAllEntreprises()).thenReturn(List.of(e));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new EntrepriseController(s)).build();
        mvc.perform(post("/entreprise/add").contentType(JSON).content("{\"nom\":\"ESPRIT\",\"adresse\":\"Ariana\"}"))
           .andExpect(status().isOk()).andExpect(jsonPath("$.nom").value("ESPRIT"));
        mvc.perform(put("/entreprise/update").contentType(JSON).content("{\"id\":1,\"nom\":\"ESPRIT\"}")).andExpect(status().isOk());
        mvc.perform(get("/entreprise/get/1")).andExpect(jsonPath("$.id").value(1));
        mvc.perform(get("/entreprise/all")).andExpect(jsonPath("$[0].adresse").value("Ariana"));
        mvc.perform(delete("/entreprise/delete/1")).andExpect(status().isOk());
        verify(s).deleteEntreprise(1L);
    }

    @Test
    void equipeController() throws Exception {
        IEquipeService s = mock(IEquipeService.class);
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("Dev");
        when(s.addEquipe(any())).thenReturn(e);
        when(s.updateEquipe(any())).thenReturn(e);
        when(s.getEquipeById(1L)).thenReturn(e);
        when(s.getAllEquipes()).thenReturn(List.of(e));
        when(s.getEquipesByEntreprise(2L)).thenReturn(List.of(e));
        when(s.assignEquipeToEntreprise(1L, 2L)).thenReturn(e);
        when(s.assignEquipeToProjet(1L, 3L)).thenReturn(e);
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new EquipeController(s)).build();
        mvc.perform(post("/equipe/add").contentType(JSON).content("{\"nom\":\"Dev\",\"entreprise\":{\"id\":2}}")).andExpect(jsonPath("$.nom").value("Dev"));
        mvc.perform(put("/equipe/update").contentType(JSON).content("{\"id\":1,\"nom\":\"Dev\"}")).andExpect(status().isOk());
        mvc.perform(get("/equipe/get/1")).andExpect(status().isOk());
        mvc.perform(get("/equipe/all")).andExpect(status().isOk());
        mvc.perform(get("/equipe/by-entreprise/2")).andExpect(status().isOk());
        mvc.perform(put("/equipe/assign-entreprise/1/2")).andExpect(status().isOk());
        mvc.perform(put("/equipe/assign-projet/1/3")).andExpect(status().isOk());
        mvc.perform(delete("/equipe/delete/1")).andExpect(status().isOk());
        verify(s).deleteEquipe(1L);
    }

    @Test
    void projetController() throws Exception {
        IProjetService s = mock(IProjetService.class);
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("DevOps");
        when(s.addProjet(any())).thenReturn(p);
        when(s.updateProjet(any())).thenReturn(p);
        when(s.getProjetById(1L)).thenReturn(p);
        when(s.getAllProjets()).thenReturn(List.of(p));
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new ProjetController(s)).build();
        mvc.perform(post("/projet/add").contentType(JSON).content("{\"sujet\":\"DevOps\"}")).andExpect(jsonPath("$.sujet").value("DevOps"));
        mvc.perform(put("/projet/update").contentType(JSON).content("{\"id\":1,\"sujet\":\"DevOps\"}")).andExpect(status().isOk());
        mvc.perform(get("/projet/get/1")).andExpect(status().isOk());
        mvc.perform(get("/projet/all")).andExpect(status().isOk());
        mvc.perform(delete("/projet/delete/1")).andExpect(status().isOk());
        verify(s).deleteProjet(1L);
    }

    @Test
    void projetDetailleController() throws Exception {
        IProjetDetailleService s = mock(IProjetDetailleService.class);
        ProjetDetaille pd = new ProjetDetaille();
        pd.setId(1L);
        pd.setTechnologie("Angular");
        when(s.addProjetDetaille(any())).thenReturn(pd);
        when(s.updateProjetDetaille(any())).thenReturn(pd);
        when(s.getProjetDetailleById(1L)).thenReturn(pd);
        when(s.getAllProjetsDetailles()).thenReturn(List.of(pd));
        when(s.getProjetDetaillesByProjet(2L)).thenReturn(List.of(pd));
        when(s.assignProjetDetailleToProjet(1L, 2L)).thenReturn(pd);
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new ProjetDetailleController(s)).build();
        mvc.perform(post("/projet-detaille/add").contentType(JSON).content("{\"technologie\":\"Angular\",\"coutProvisoire\":1500,\"dateDebut\":\"2026-12-01\"}"))
           .andExpect(jsonPath("$.technologie").value("Angular"));
        mvc.perform(put("/projet-detaille/update").contentType(JSON).content("{\"id\":1}")).andExpect(status().isOk());
        mvc.perform(get("/projet-detaille/get/1")).andExpect(status().isOk());
        mvc.perform(get("/projet-detaille/all")).andExpect(status().isOk());
        mvc.perform(get("/projet-detaille/by-projet/2")).andExpect(status().isOk());
        mvc.perform(put("/projet-detaille/assign-projet/1/2")).andExpect(status().isOk());
        mvc.perform(delete("/projet-detaille/delete/1")).andExpect(status().isOk());
        verify(s).deleteProjetDetaille(1L);
    }
}
