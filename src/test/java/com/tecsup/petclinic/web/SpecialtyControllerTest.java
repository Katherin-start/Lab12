package com.tecsup.petclinic.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class SpecialtyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAllSpecialties() throws Exception {
        mockMvc.perform(get("/specialties"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/hal+json"))
                .andExpect(jsonPath("$._embedded.specialties").exists());
    }

    @Test
    public void testCreateSpecialty() throws Exception {
        String specialtyJson = """
            {
                "name": "Cardiologia"
            }
            """;

        mockMvc.perform(post("/specialties")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(specialtyJson))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    public void testCreateAndRetrieveSpecialty() throws Exception {
        String specialtyJson = """
            {
                "name": "Dermatologia"
            }
            """;


        String location = mockMvc.perform(post("/specialties")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(specialtyJson))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");


        if (location != null) {
            mockMvc.perform(get(location))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType("application/hal+json"))
                    .andExpect(jsonPath("$.name").value("Dermatologia"));
        }
    }
}