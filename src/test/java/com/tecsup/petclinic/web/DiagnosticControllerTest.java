package com.tecsup.petclinic.web;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
public class DiagnosticControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testAvailableEndpoints() throws Exception {
        // Prueba diferentes endpoints posibles
        String[] endpoints = {
                "/vets", "/owners", "/pets", "/specialties", "/types", "/visits",
                "/api/vets", "/api/owners", "/api/pets", "/api/specialties"
        };

        for (String endpoint : endpoints) {
            System.out.println("Testing endpoint: " + endpoint);
            try {
                mockMvc.perform(get(endpoint))
                        .andExpect(status().isOk());
                System.out.println("✅ Found: " + endpoint);
            } catch (Exception e) {
                System.out.println("❌ Not found: " + endpoint);
            }
        }
    }
}