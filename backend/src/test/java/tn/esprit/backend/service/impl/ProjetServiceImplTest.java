package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock ProjetRepository projetRepository;
    @InjectMocks ProjetServiceImpl service;

    private Projet projet() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("Test");
        return p;
    }

    @Test
    void add_saves() {
        Projet p = projet();
        when(projetRepository.save(p)).thenReturn(p);
        assertEquals("Test", service.addProjet(p).getSujet());
    }

    @Test
    void update_saves() {
        Projet p = projet();
        when(projetRepository.save(p)).thenReturn(p);
        assertSame(p, service.updateProjet(p));
    }

    @Test
    void delete_callsRepository() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getById_found() {
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet()));
        assertNotNull(service.getProjetById(1L));
    }

    @Test
    void getById_notFound() {
        when(projetRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetById(9L));
    }

    @Test
    void getAll_returnsList() {
        when(projetRepository.findAll()).thenReturn(List.of(projet()));
        assertEquals(1, service.getAllProjets().size());
    }
}
