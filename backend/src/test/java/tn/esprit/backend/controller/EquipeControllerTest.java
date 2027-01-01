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
import tn.esprit.backend.dto.EquipeDTO;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock IEquipeService service;
    @InjectMocks EquipeController controller;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private EquipeDTO dto() {
        return new EquipeDTO(1L, "Eq", "Java", 2L, List.of(3L));
    }

    @Test
    void add_isSuccessful() throws Exception {
        when(service.addEquipe(any())).thenReturn(dto());
        mvc.perform(post("/equipe/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nom\":\"Eq\",\"specialite\":\"Java\"}"))
           .andExpect(status().is2xxSuccessful());
    }

    @Test
    void update_returns200() throws Exception {
        when(service.updateEquipe(any())).thenReturn(dto());
        mvc.perform(put("/equipe/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":1,\"nom\":\"Eq\",\"specialite\":\"Java\"}"))
           .andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mvc.perform(delete("/equipe/delete/1")).andExpect(status().isNoContent());
    }

    @Test
    void get_returns200() throws Exception {
        when(service.getEquipeById(1L)).thenReturn(dto());
        mvc.perform(get("/equipe/get/1"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$.nom").value("Eq"));
    }

    @Test
    void all_returns200() throws Exception {
        when(service.getAllEquipes()).thenReturn(List.of(dto()));
        mvc.perform(get("/equipe/all")).andExpect(status().isOk());
    }

    @Test
    void byEntreprise_returns200() throws Exception {
        when(service.getEquipesByEntreprise(2L)).thenReturn(List.of(dto()));
        mvc.perform(get("/equipe/by-entreprise/2")).andExpect(status().isOk());
    }

    @Test
    void assignEntreprise_returns200() throws Exception {
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(dto());
        mvc.perform(put("/equipe/assign-entreprise/1/2")).andExpect(status().isOk());
    }

    @Test
    void assignProjet_returns200() throws Exception {
        when(service.assignEquipeToProjet(1L, 3L)).thenReturn(dto());
        mvc.perform(put("/equipe/assign-projet/1/3")).andExpect(status().isOk());
    }
}
