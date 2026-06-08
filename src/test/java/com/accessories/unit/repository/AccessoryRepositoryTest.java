package com.accessories.unit.repository;

import com.accessories.entity.Accessory;
import com.accessories.repository.AccessoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class AccessoryRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private AccessoryRepository accessoryRepository;

    @Test
    void testFindByNameContainingIgnoreCase_ShouldReturnMatching() {
        // Arrange
        Accessory accessory = new Accessory();
        accessory.setName("iPhone 15 Pro Case");
        accessory.setPrice(new BigDecimal("29.99"));
        accessory.setType("Case");
        accessory.setStock(50);
        entityManager.persist(accessory);
        entityManager.flush();

        // Act
        List<Accessory> found = accessoryRepository.findByNameContainingIgnoreCase("iphone");

        // Assert
        assertFalse(found.isEmpty());
        assertEquals("iPhone 15 Pro Case", found.get(0).getName());
    }

    @Test
    void testSaveAccessory_ShouldGenerateId() {
        // Arrange
        Accessory accessory = new Accessory();
        accessory.setName("Test Product");
        accessory.setPrice(new BigDecimal("19.99"));
        accessory.setType("Charger");
        accessory.setStock(100);

        // Act
        Accessory saved = accessoryRepository.save(accessory);

        // Assert
        assertNotNull(saved.getId());
        assertEquals("Test Product", saved.getName());
    }
}