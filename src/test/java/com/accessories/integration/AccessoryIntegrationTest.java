package com.accessories.integration;

import com.accessories.entity.Accessory;
import com.accessories.repository.AccessoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.http.*;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class AccessoryIntegrationTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Autowired
    private AccessoryRepository accessoryRepository;

    private String baseUrl;

    @BeforeEach
    void setUp() {
        baseUrl = "http://localhost:" + port + "/api/accessories";
        accessoryRepository.deleteAll();
    }

    @Test
    void testCreateAndGetAccessory_IntegrationSuccess() {
        // Create
        Accessory accessory = new Accessory();
        accessory.setName("Integration Test Case");
        accessory.setPrice(new BigDecimal("49.99"));
        accessory.setType("Case");
        accessory.setStock(100);

        ResponseEntity<Accessory> postResponse = restTemplate.postForEntity(
            baseUrl, accessory, Accessory.class);
        
        assertEquals(HttpStatus.CREATED, postResponse.getStatusCode());
        assertNotNull(postResponse.getBody().getId());

        // Get
        Long id = postResponse.getBody().getId();
        ResponseEntity<Accessory> getResponse = restTemplate.getForEntity(
            baseUrl + "/" + id, Accessory.class);
        
        assertEquals(HttpStatus.OK, getResponse.getStatusCode());
        assertEquals("Integration Test Case", getResponse.getBody().getName());
    }

    @Test
    void testGetAllAccessories_ShouldReturnList() {
        // Given
        Accessory accessory = new Accessory();
        accessory.setName("Test Product");
        accessory.setPrice(new BigDecimal("19.99"));
        accessory.setType("Charger");
        accessory.setStock(10);
        accessoryRepository.save(accessory);

        // When
        ResponseEntity<Accessory[]> response = restTemplate.getForEntity(
            baseUrl, Accessory[].class);

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().length > 0);
    }

    @Test
    void testUpdateAccessory_ShouldModifyData() {
        // Given
        Accessory accessory = new Accessory();
        accessory.setName("Original Name");
        accessory.setPrice(new BigDecimal("9.99"));
        accessory.setType("Charger");
        accessory.setStock(5);
        Accessory saved = accessoryRepository.save(accessory);

        // When
        saved.setName("Updated Name");
        HttpEntity<Accessory> request = new HttpEntity<>(saved);
        ResponseEntity<Accessory> response = restTemplate.exchange(
            baseUrl + "/" + saved.getId(),
            HttpMethod.PUT,
            request,
            Accessory.class
        );

        // Then
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Updated Name", response.getBody().getName());
    }

    @Test
    void testDeleteAccessory_ShouldRemoveData() {
        // Given
        Accessory accessory = new Accessory();
        accessory.setName("To Delete");
        accessory.setPrice(new BigDecimal("5.99"));
        accessory.setType("Screen Protector");
        accessory.setStock(20);
        Accessory saved = accessoryRepository.save(accessory);

        // When
        restTemplate.delete(baseUrl + "/" + saved.getId());

        // Then
        ResponseEntity<Accessory> response = restTemplate.getForEntity(
            baseUrl + "/" + saved.getId(), Accessory.class);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
    }
}