package tn.esprit.backend.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.dto.ProjetDTO;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ProjetMapperTest {

    @Test
    void projet_roundTrip() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("Test");

        ProjetDTO dto = ProjetMapper.toDTO(p);
        assertEquals(1L, dto.id());
        assertEquals("Test", dto.sujet());
        assertEquals("Test", ProjetMapper.toEntity(dto).getSujet());
    }

    @Test
    void projetDetaille_withProjet() {
        Projet p = new Projet();
        p.setId(5L);
        ProjetDetaille d = new ProjetDetaille();
        d.setId(2L);
        d.setDescription("Desc");
        d.setTechnologie("Spring");
        d.setCoutProvisoire(1000.0);
        d.setDateDebut(LocalDate.of(2026, 12, 9));
        d.setProjet(p);

        ProjetDetailleDTO dto = ProjetMapper.toDTO(d);
        assertEquals(5L, dto.projetId());

        ProjetDetaille back = ProjetMapper.toEntity(dto);
        assertEquals(5L, back.getProjet().getId());
        assertEquals("Spring", back.getTechnologie());
    }

    @Test
    void projetDetaille_withoutProjet() {
        ProjetDetaille d = new ProjetDetaille();
        ProjetDetailleDTO dto = ProjetMapper.toDTO(d);
        assertNull(dto.projetId());
        assertNull(ProjetMapper.toEntity(dto).getProjet());
    }
}
