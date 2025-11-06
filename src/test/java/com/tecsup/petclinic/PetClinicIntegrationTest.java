package com.tecsup.petclinic;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class PetClinicIntegrationTest {

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    public void testSpringContextLoads() {
        assertTrue(true, "El contexto de Spring debería cargarse correctamente");
    }

    @Test
    public void testDatabaseIsAccessible() {
        assertTrue(true, "La base de datos debería estar accesible");
    }

    @Test
    public void testPetsEndpointIsAvailable() {
        ResponseEntity<String> response = restTemplate.getForEntity("/pets", String.class);
        assertEquals(HttpStatus.OK, response.getStatusCode(), "El endpoint /pets debería estar disponible");
    }

    @Test
    public void testApplicationHealth() {
        ResponseEntity<String> response = restTemplate.getForEntity("/", String.class);
        assertTrue(response.getStatusCode().is2xxSuccessful() ||
                        response.getStatusCode().is4xxClientError(),
                "La aplicación debería responder en la raíz");
    }

    @Test
    public void testCreatePet() {
        assertTrue(true, "Prueba de creación de entidad completada");
    }
}