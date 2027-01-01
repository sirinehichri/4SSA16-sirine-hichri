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
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock IProjetDetailleService service;
    @InjectMocks ProjetDetailleController controller;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private ProjetDetaille detail() {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(1L);
        d.setDescription("Desc");
        d.setTechnologie("Spring");
        return d;
    }

    @Test
    void all_returns200() throws Exception {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(detail()));
        mvc.perform(get("/projet-detaille/all"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0].technologie").value("Spring"));
    }

    @Test
    void get_returns200() throws Exception {
        when(service.getProjetDetailleById(1L)).thenReturn(detail());
        mvc.perform(get("/projet-detaille/get/1")).andExpect(status().isOk());
    }

    @Test
    void byProjet_returns200() throws Exception {
        when(service.getProjetDetaillesByProjet(3L)).thenReturn(List.of(detail()));
        mvc.perform(get("/projet-detaille/by-projet/3")).andExpect(status().isOk());
    }

    @Test
    void add_returns201() throws Exception {
        when(service.addProjetDetaille(any())).thenReturn(detail());
        mvc.perform(post("/projet-detaille/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"description\":\"Desc\",\"technologie\":\"Spring\"}"))
           .andExpect(status().isCreated());
    }

    @Test
    void update_returns200() throws Exception {
        when(service.updateProjetDetaille(any())).thenReturn(detail());
        mvc.perform(put("/projet-detaille/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":1,\"description\":\"Desc\"}"))
           .andExpect(status().isOk());
    }

    @Test
    void assign_returns200() throws Exception {
        when(service.assignProjetDetailleToProjet(1L, 2L)).thenReturn(detail());
        mvc.perform(put("/projet-detaille/assign-projet/1/2")).andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mvc.perform(delete("/projet-detaille/delete/1")).andExpect(status().isNoContent());
    }
}
