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
import tn.esprit.backend.service.impl.EquipeServiceImpl;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {
    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl service;

    private Equipe equipe() {
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("alpha");
        e.setProjets(new ArrayList<>());
        return e;
    }

    private Entreprise entreprise() {
        Entreprise e = new Entreprise();
        e.setId(2L);
        return e;
    }

    private Projet projet() {
        Projet p = new Projet();
        p.setId(3L);
        return p;
    }

    @Test
    void addEtUpdate() {
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise()));
        when(projetRepository.findAllById(List.of(3L))).thenReturn(List.of(projet()));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));
        EquipeDTO dto = new EquipeDTO(1L, "alpha", "java", 2L, List.of(3L));

        assertEquals(2L, service.addEquipe(dto).getEntrepriseId());
        assertEquals(List.of(3L), service.updateEquipe(dto).getProjetIds());
    }

    @Test
    void getEtListes() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe()));
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        when(equipeRepository.findAll()).thenReturn(List.of(equipe()));
        when(equipeRepository.findByEntrepriseId(2L)).thenReturn(List.of(equipe()));

        assertEquals("alpha", service.getEquipeById(1L).getNom());
        assertNull(service.getEquipeById(9L));
        assertEquals(1, service.getAllEquipes().size());
        assertEquals(1, service.getEquipesByEntreprise(2L).size());
    }

    @Test
    void delete() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void affecterEntrepriseEtProjet() {
        Equipe e = equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise()));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet()));
        when(equipeRepository.save(e)).thenReturn(e);

        assertEquals(2L, service.assignEquipeToEntreprise(1L, 2L).getEntrepriseId());
        assertEquals(List.of(3L), service.assignEquipeToProjet(1L, 3L).getProjetIds());
    }
}
