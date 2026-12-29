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
import tn.esprit.backend.service.impl.EntrepriseServiceImpl;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {
    @Mock EntrepriseRepository repository;
    @InjectMocks EntrepriseServiceImpl service;

    private Entreprise esprit() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("esprit");
        e.setAdresse("tunis");
        return e;
    }

    @Test
    void addEntreprise() {
        when(repository.save(any(Entreprise.class))).thenReturn(esprit());
        EntrepriseDTO result = service.addEntreprise(new EntrepriseDTO(null, "esprit", "tunis"));
        assertEquals(1L, result.getId());
        assertEquals("esprit", result.getNom());
    }

    @Test
    void updateEntreprise() {
        Entreprise e = esprit();
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        when(repository.save(e)).thenReturn(e);
        EntrepriseDTO result = service.updateEntreprise(new EntrepriseDTO(1L, "nouveau", "ariana"));
        assertEquals("nouveau", result.getNom());
        assertEquals("ariana", result.getAdresse());
    }

    @Test
    void updateSansId() {
        EntrepriseDTO dto = new EntrepriseDTO(null, "x", "y");
        assertThrows(IllegalArgumentException.class, () -> service.updateEntreprise(dto));
    }

    @Test
    void updateInexistante() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        EntrepriseDTO dto = new EntrepriseDTO(9L, "x", "y");
        assertThrows(RuntimeException.class, () -> service.updateEntreprise(dto));
    }

    @Test
    void deleteEntreprise() {
        service.deleteEntreprise(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getById() {
        when(repository.findById(1L)).thenReturn(Optional.of(esprit()));
        assertEquals("esprit", service.getEntrepriseById(1L).getNom());
    }

    @Test
    void getAll() {
        when(repository.findAll()).thenReturn(List.of(esprit()));
        assertEquals(1, service.getAllEntreprises().size());
    }
}
