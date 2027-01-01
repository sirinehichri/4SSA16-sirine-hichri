package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock ProjetDetailleRepository projetDetailleRepository;
    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetDetailleServiceImpl service;

    private ProjetDetaille detail() {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(1L);
        d.setDescription("Desc");
        return d;
    }

    @Test
    void add_saves() {
        ProjetDetaille d = detail();
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertSame(d, service.addProjetDetaille(d));
    }

    @Test
    void update_saves() {
        ProjetDetaille d = detail();
        when(projetDetailleRepository.save(d)).thenReturn(d);
        assertSame(d, service.updateProjetDetaille(d));
    }

    @Test
    void delete_callsRepository() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getById_found() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail()));
        assertNotNull(service.getProjetDetailleById(1L));
    }

    @Test
    void getById_notFound() {
        when(projetDetailleRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetDetailleById(9L));
    }

    @Test
    void getAll_returnsList() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(detail()));
        assertEquals(1, service.getAllProjetsDetailles().size());
    }

    @Test
    void getByProjet_returnsList() {
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(detail()));
        assertEquals(1, service.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void assign_setsProjet() {
        Projet p = new Projet();
        p.setId(3L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(detail()));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(p));
        when(projetDetailleRepository.save(any(ProjetDetaille.class)))
                .thenAnswer(i -> i.getArgument(0));

        ProjetDetaille result = service.assignProjetDetailleToProjet(1L, 3L);
        assertEquals(3L, result.getProjet().getId());
    }
}
