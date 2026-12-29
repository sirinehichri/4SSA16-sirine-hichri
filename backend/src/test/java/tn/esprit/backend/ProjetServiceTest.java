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
import tn.esprit.backend.service.impl.ProjetDetailleServiceImpl;
import tn.esprit.backend.service.impl.ProjetServiceImpl;

@ExtendWith(MockitoExtension.class)
class ProjetServiceTest {
    @Mock ProjetRepository projetRepository;
    @Mock ProjetDetailleRepository detailleRepository;
    @InjectMocks ProjetServiceImpl projetService;
    @InjectMocks ProjetDetailleServiceImpl detailleService;

    @Test
    void crudProjet() {
        Projet p = new Projet();
        when(projetRepository.save(p)).thenReturn(p);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(p));
        when(projetRepository.findAll()).thenReturn(List.of(p));

        assertSame(p, projetService.addProjet(p));
        assertSame(p, projetService.updateProjet(p));
        assertSame(p, projetService.getProjetById(1L));
        assertEquals(1, projetService.getAllProjets().size());
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void crudProjetDetaille() {
        ProjetDetaille d = new ProjetDetaille();
        Projet p = new Projet();
        when(detailleRepository.save(d)).thenReturn(d);
        when(detailleRepository.findById(1L)).thenReturn(Optional.of(d));
        when(detailleRepository.findAll()).thenReturn(List.of(d));
        when(detailleRepository.findByProjetId(2L)).thenReturn(List.of(d));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(p));

        assertSame(d, detailleService.addProjetDetaille(d));
        assertSame(d, detailleService.updateProjetDetaille(d));
        assertSame(d, detailleService.getProjetDetailleById(1L));
        assertEquals(1, detailleService.getAllProjetsDetailles().size());
        assertEquals(1, detailleService.getProjetDetaillesByProjet(2L).size());
        assertSame(p, detailleService.assignProjetDetailleToProjet(1L, 2L).getProjet());
        detailleService.deleteProjetDetaille(1L);
        verify(detailleRepository).deleteById(1L);
    }
}
