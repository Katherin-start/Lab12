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
public class VetControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAllVets() throws Exception {
        mockMvc.perform(get("/vets"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/hal+json"))
                .andExpect(jsonPath("$._embedded.vets").exists());
    }

    @Test
    public void testCreateVet() throws Exception {
        String vetJson = """
            {
                "firstName": "Maria",
                "lastName": "Gonzales"
            }
            """;

        mockMvc.perform(post("/vets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(vetJson))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    public void testCreateAndRetrieveVet() throws Exception {
        String vetJson = """
            {
                "firstName": "Carlos",
                "lastName": "Lopez"
            }
            """;


        String location = mockMvc.perform(post("/vets")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(vetJson))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");


        if (location != null) {
            mockMvc.perform(get(location))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType("application/hal+json"))
                    .andExpect(jsonPath("$.firstName").value("Carlos"))
                    .andExpect(jsonPath("$.lastName").value("Lopez"));
        }
    }
}