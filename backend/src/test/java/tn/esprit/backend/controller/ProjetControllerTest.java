package tn.esprit.backend.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock IProjetService projetService;
    @InjectMocks ProjetController controller;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private Projet projet() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("Test");
        return p;
    }

    @Test
    void all_returns200() throws Exception {
        when(projetService.getAllProjets()).thenReturn(List.of(projet()));
        mvc.perform(get("/projet/all"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0].sujet").value("Test"));
    }

    @Test
    void get_returns200() throws Exception {
        when(projetService.getProjetById(1L)).thenReturn(projet());
        mvc.perform(get("/projet/get/1"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void add_returns201() throws Exception {
        when(projetService.addProjet(any())).thenReturn(projet());
        mvc.perform(post("/projet/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"sujet\":\"Test\"}"))
           .andExpect(status().isCreated())
           .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void update_returns200() throws Exception {
        when(projetService.updateProjet(any())).thenReturn(projet());
        mvc.perform(put("/projet/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":1,\"sujet\":\"Test\"}"))
           .andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mvc.perform(delete("/projet/delete/1")).andExpect(status().isNoContent());
    }
}
