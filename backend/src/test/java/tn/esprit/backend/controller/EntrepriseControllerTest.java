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
import tn.esprit.backend.dto.EntrepriseDTO;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock IEntrepriseService service;
    @InjectMocks EntrepriseController controller;

    MockMvc mvc;

    @BeforeEach
    void setUp() {
        mvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    private EntrepriseDTO dto() {
        return new EntrepriseDTO(1L, "Ent", "Tunis");
    }

    @Test
    void add_returns201() throws Exception {
        when(service.addEntreprise(any())).thenReturn(dto());
        mvc.perform(post("/entreprise/add")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"nom\":\"Ent\",\"adresse\":\"Tunis\"}"))
           .andExpect(status().isCreated())
           .andExpect(jsonPath("$.nom").value("Ent"));
    }

    @Test
    void update_returns200() throws Exception {
        when(service.updateEntreprise(any())).thenReturn(dto());
        mvc.perform(put("/entreprise/update")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"id\":1,\"nom\":\"Ent\",\"adresse\":\"Tunis\"}"))
           .andExpect(status().isOk());
    }

    @Test
    void delete_returns204() throws Exception {
        mvc.perform(delete("/entreprise/delete/1")).andExpect(status().isNoContent());
    }

    @Test
    void get_found_returns200() throws Exception {
        when(service.getEntrepriseById(1L)).thenReturn(dto());
        mvc.perform(get("/entreprise/get/1")).andExpect(status().isOk());
    }

    @Test
    void get_notFound_returns404() throws Exception {
        when(service.getEntrepriseById(9L)).thenReturn(null);
        mvc.perform(get("/entreprise/get/9")).andExpect(status().isNotFound());
    }

    @Test
    void all_returns200() throws Exception {
        when(service.getAllEntreprises()).thenReturn(List.of(dto()));
        mvc.perform(get("/entreprise/all"))
           .andExpect(status().isOk())
           .andExpect(jsonPath("$[0].adresse").value("Tunis"));
    }
}
