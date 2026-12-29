package tn.esprit.backend;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.*;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import org.springframework.http.HttpStatus;
import tn.esprit.backend.controller.*;
import tn.esprit.backend.service.*;

@ExtendWith(MockitoExtension.class)
class ControllersTest {
    @Mock IEntrepriseService entrepriseService;
    @Mock IEquipeService equipeService;
    @Mock IProjetService projetService;
    @Mock IProjetDetailleService detailleService;
    @InjectMocks EntrepriseController entrepriseController;
    @InjectMocks EquipeController equipeController;
    @InjectMocks ProjetController projetController;
    @InjectMocks ProjetDetailleController detailleController;

    @Test
    void entreprise() {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "esprit", "tunis");
        when(entrepriseService.addEntreprise(dto)).thenReturn(dto);
        when(entrepriseService.updateEntreprise(dto)).thenReturn(dto);
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(dto);
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(dto));

        assertEquals(HttpStatus.CREATED, entrepriseController.addEntreprise(dto).getStatusCode());
        assertEquals(dto, entrepriseController.updateEntreprise(dto).getBody());
        assertEquals(dto, entrepriseController.getEntrepriseById(1L).getBody());
        assertEquals(HttpStatus.NOT_FOUND, entrepriseController.getEntrepriseById(9L).getStatusCode());
        assertEquals(1, entrepriseController.getAllEntreprises().getBody().size());
        assertEquals(HttpStatus.NO_CONTENT, entrepriseController.deleteEntreprise(1L).getStatusCode());
    }

    @Test
    void equipe() {
        EquipeDTO dto = new EquipeDTO();
        when(equipeService.addEquipe(dto)).thenReturn(dto);
        when(equipeService.updateEquipe(dto)).thenReturn(dto);
        when(equipeService.getEquipeById(1L)).thenReturn(dto);
        when(equipeService.getAllEquipes()).thenReturn(List.of(dto));
        when(equipeService.getEquipesByEntreprise(2L)).thenReturn(List.of(dto));
        when(equipeService.assignEquipeToEntreprise(1L, 2L)).thenReturn(dto);
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(dto);

        assertEquals(HttpStatus.CREATED, equipeController.addEquipe(dto).getStatusCode());
        assertEquals(dto, equipeController.updateEquipe(dto).getBody());
        assertEquals(dto, equipeController.getEquipeById(1L).getBody());
        assertEquals(1, equipeController.getAllEquipes().getBody().size());
        assertEquals(1, equipeController.getEquipesByEntreprise(2L).getBody().size());
        assertEquals(dto, equipeController.assignEquipeToEntreprise(1L, 2L).getBody());
        assertEquals(dto, equipeController.assignEquipeToProjet(1L, 3L).getBody());
        assertEquals(HttpStatus.NO_CONTENT, equipeController.deleteEquipe(1L).getStatusCode());
    }

    @Test
    void projet() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("devops");
        ProjetDTO dto = new ProjetDTO(1L, "devops");
        when(projetService.addProjet(any(Projet.class))).thenReturn(p);
        when(projetService.updateProjet(any(Projet.class))).thenReturn(p);
        when(projetService.getProjetById(1L)).thenReturn(p);
        when(projetService.getAllProjets()).thenReturn(List.of(p));

        assertEquals(dto, projetController.addProjet(dto).getBody());
        assertEquals(dto, projetController.updateProjet(dto).getBody());
        assertEquals(dto, projetController.getProjetById(1L).getBody());
        assertEquals(1, projetController.getAllProjets().getBody().size());
        assertEquals(HttpStatus.NO_CONTENT, projetController.deleteProjet(1L).getStatusCode());
    }

    @Test
    void projetDetaille() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(1L, "api", "spring", 100.0,
                LocalDate.of(2026, 1, 1), 2L);
        Projet p = new Projet();
        p.setId(2L);
        ProjetDetaille d = new ProjetDetaille(1L, "api", "spring", 100.0,
                LocalDate.of(2026, 1, 1), p);
        when(detailleService.addProjetDetaille(any(ProjetDetaille.class))).thenReturn(d);
        when(detailleService.updateProjetDetaille(any(ProjetDetaille.class))).thenReturn(d);
        when(detailleService.getProjetDetailleById(1L)).thenReturn(d);
        when(detailleService.getAllProjetsDetailles()).thenReturn(List.of(d));
        when(detailleService.getProjetDetaillesByProjet(2L)).thenReturn(List.of(d));
        when(detailleService.assignProjetDetailleToProjet(1L, 2L)).thenReturn(d);

        assertEquals(dto, detailleController.addProjetDetaille(dto).getBody());
        assertEquals(dto, detailleController.updateProjetDetaille(dto).getBody());
        assertEquals(dto, detailleController.getProjetDetailleById(1L).getBody());
        assertEquals(1, detailleController.getAllProjetsDetailles().getBody().size());
        assertEquals(1, detailleController.getProjetDetaillesByProjet(2L).getBody().size());
        assertEquals(dto, detailleController.assignProjetDetailleToProjet(1L, 2L).getBody());
        assertEquals(HttpStatus.NO_CONTENT, detailleController.deleteProjetDetaille(1L).getStatusCode());
    }
}
