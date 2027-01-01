package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock EntrepriseRepository entrepriseRepository;
    @InjectMocks EntrepriseServiceImpl service;

    private Entreprise entreprise() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Ent");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void add_returnsDto() {
        when(entrepriseRepository.save(any(Entreprise.class))).thenReturn(entreprise());
        EntrepriseDTO result = service.addEntreprise(new EntrepriseDTO(null, "Ent", "Tunis"));
        assertEquals("Ent", result.getNom());
        assertEquals("Tunis", result.getAdresse());
    }

    @Test
    void update_withoutId_throws() {
        EntrepriseDTO dto = new EntrepriseDTO(null, "Ent", "Tunis");
        assertThrows(IllegalArgumentException.class, () -> service.updateEntreprise(dto));
    }

    @Test
    void update_notFound_throws() {
        when(entrepriseRepository.findById(9L)).thenReturn(Optional.empty());
        EntrepriseDTO dto = new EntrepriseDTO(9L, "Ent", "Tunis");
        assertThrows(RuntimeException.class, () -> service.updateEntreprise(dto));
    }

    @Test
    void update_ok() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise()));
        when(entrepriseRepository.save(any(Entreprise.class))).thenAnswer(i -> i.getArgument(0));
        EntrepriseDTO result = service.updateEntreprise(new EntrepriseDTO(1L, "Nouveau", "Sfax"));
        assertEquals("Nouveau", result.getNom());
        assertEquals("Sfax", result.getAdresse());
    }

    @Test
    void delete_callsRepository() {
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getById_found() {
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise()));
        assertEquals("Ent", service.getEntrepriseById(1L).getNom());
    }

    @Test
    void getById_notFound() {
        when(entrepriseRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(9L));
    }

    @Test
    void getAll_returnsList() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(entreprise()));
        assertEquals(1, service.getAllEntreprises().size());
    }
}
