package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock EquipeRepository equipeRepository;
    @Mock EntrepriseRepository entrepriseRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks EquipeServiceImpl service;

    private Entreprise entreprise() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Ent");
        return e;
    }

    private Projet projet() {
        Projet p = new Projet();
        p.setId(10L);
        p.setSujet("Projet");
        return p;
    }

    private Equipe equipe() {
        Equipe e = new Equipe();
        e.setId(5L);
        e.setNom("Eq");
        e.setSpecialite("Java");
        e.setEntreprise(entreprise());
        e.setProjets(new ArrayList<>(List.of(projet())));
        return e;
    }

    @Test
    void add_withEntrepriseAndProjets() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise()));
        when(projetRepository.findAllById(List.of(10L))).thenReturn(List.of(projet()));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        EquipeDTO result = service.addEquipe(new EquipeDTO(null, "Eq", "Java", 1L, List.of(10L)));

        assertEquals("Eq", result.getNom());
        assertEquals(1L, result.getEntrepriseId());
        assertEquals(List.of(10L), result.getProjetIds());
    }

    @Test
    void add_withoutRelations() {
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        EquipeDTO result = service.addEquipe(new EquipeDTO(null, "Eq", "Java", null, null));

        assertNull(result.getEntrepriseId());
        assertTrue(result.getProjetIds().isEmpty());
    }

    @Test
    void update_saves() {
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        EquipeDTO result = service.updateEquipe(new EquipeDTO(5L, "Modif", "Spring", null, null));

        assertEquals(5L, result.getId());
        assertEquals("Modif", result.getNom());
    }

    @Test
    void delete_callsRepository() {
        service.deleteEquipe(5L);
        verify(equipeRepository).deleteById(5L);
    }

    @Test
    void getById_found() {
        when(equipeRepository.findById(5L)).thenReturn(Optional.of(equipe()));
        EquipeDTO result = service.getEquipeById(5L);
        assertEquals("Eq", result.getNom());
        assertEquals(1L, result.getEntrepriseId());
    }

    @Test
    void getById_notFound() {
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEquipeById(9L));
    }

    @Test
    void getAll_handlesNullProjets() {
        Equipe sansProjets = new Equipe();
        sansProjets.setProjets(null);
        when(equipeRepository.findAll()).thenReturn(List.of(equipe(), sansProjets));

        List<EquipeDTO> result = service.getAllEquipes();

        assertEquals(2, result.size());
        assertEquals(List.of(10L), result.get(0).getProjetIds());
        assertTrue(result.get(1).getProjetIds().isEmpty());
    }

    @Test
    void getByEntreprise_returnsList() {
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(List.of(equipe()));
        assertEquals(1, service.getEquipesByEntreprise(1L).size());
    }

    @Test
    void assignToEntreprise_setsEntreprise() {
        Equipe e = new Equipe();
        e.setId(5L);
        when(equipeRepository.findById(5L)).thenReturn(Optional.of(e));
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise()));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        EquipeDTO result = service.assignEquipeToEntreprise(5L, 1L);
        assertEquals(1L, result.getEntrepriseId());
    }

    @Test
    void assignToProjet_addsProjet() {
        Equipe e = new Equipe();
        e.setId(5L);
        e.setProjets(new ArrayList<>());
        when(equipeRepository.findById(5L)).thenReturn(Optional.of(e));
        when(projetRepository.findById(10L)).thenReturn(Optional.of(projet()));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(i -> i.getArgument(0));

        EquipeDTO result = service.assignEquipeToProjet(5L, 10L);
        assertEquals(List.of(10L), result.getProjetIds());
    }
}
