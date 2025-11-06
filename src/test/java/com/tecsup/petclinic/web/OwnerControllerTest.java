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
public class OwnerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testGetAllOwners() throws Exception {
        mockMvc.perform(get("/owners"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/hal+json"))
                .andExpect(jsonPath("$._embedded.owners").exists())
                .andExpect(jsonPath("$._embedded.owners[0].firstName").exists());
    }

    @Test
    public void testCreateOwner() throws Exception {
        String ownerJson = """
            {
                "firstName": "Carlos",
                "lastName": "Perez",
                "address": "Av. Siempre Viva 123",
                "city": "Lima",
                "telephone": "987654321"
            }
            """;

        mockMvc.perform(post("/owners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(ownerJson))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    public void testCreateAndRetrieveOwner() throws Exception {
        String ownerJson = """
            {
                "firstName": "Maria",
                "lastName": "Garcia",
                "address": "Calle Falsa 123",
                "city": "Lima",
                "telephone": "987654321"
            }
            """;


        String location = mockMvc.perform(post("/owners")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(ownerJson))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getHeader("Location");


        if (location != null) {
            mockMvc.perform(get(location))
                    .andExpect(status().isOk())
                    .andExpect(content().contentType("application/hal+json"))
                    .andExpect(jsonPath("$.firstName").value("Maria"))
                    .andExpect(jsonPath("$.lastName").value("Garcia"));
        }
    }
}