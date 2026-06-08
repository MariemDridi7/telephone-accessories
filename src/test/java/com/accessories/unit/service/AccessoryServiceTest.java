package com.accessories.unit.service;
import java.util.Optional;
import com.accessories.entity.Accessory;
import com.accessories.repository.AccessoryRepository;
import com.accessories.service.AccessoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccessoryServiceTest {

    @Mock
    private AccessoryRepository accessoryRepository;

    @InjectMocks
    private AccessoryService accessoryService;

    private Accessory accessory;

    @BeforeEach
    void setUp() {
        accessory = new Accessory();
        accessory.setId(1L);
        accessory.setName("iPhone Case");
        accessory.setPrice(new BigDecimal("29.99"));
        accessory.setType("Case");
        accessory.setStock(50);
    }

    @Test
    void testGetAllAccessories_ShouldReturnList() {
        // Arrange
        List<Accessory> accessories = Arrays.asList(accessory);
        when(accessoryRepository.findAll()).thenReturn(accessories);

        // Act
        List<Accessory> result = accessoryService.getAllAccessories();

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("iPhone Case", result.get(0).getName());
        verify(accessoryRepository, times(1)).findAll();
    }

    @Test
    void testGetAccessoryById_WhenExists_ShouldReturnAccessory() {
        // Arrange
        when(accessoryRepository.findById(1L)).thenReturn(Optional.of(accessory));

        // Act
        Accessory result = accessoryService.getAccessoryById(1L);

        // Assert
        assertNotNull(result);
        assertEquals("iPhone Case", result.getName());
    }

    @Test
void testGetAccessoryById_WhenNotExists_ShouldThrowException() {
    Long nonExistentId = 99L;
    
    // Mock pour retourner Optional.empty()
    when(accessoryRepository.findById(nonExistentId)).thenReturn(Optional.empty());

    // Vérifier que l'exception est bien lancée
    RuntimeException exception = assertThrows(RuntimeException.class, () -> {
        accessoryService.getAccessoryById(nonExistentId);
    });
    
    assertTrue(exception.getMessage().contains("not found"));
}

    @Test
    void testCreateAccessory_ShouldSaveAndReturn() {
        // Arrange
        when(accessoryRepository.save(any(Accessory.class))).thenReturn(accessory);

        // Act
        Accessory result = accessoryService.createAccessory(accessory);

        // Assert
        assertNotNull(result);
        assertEquals("iPhone Case", result.getName());
        verify(accessoryRepository, times(1)).save(accessory);
    }

    @Test
    void testUpdateAccessory_WhenExists_ShouldUpdate() {
        // Arrange
        Accessory updated = new Accessory();
        updated.setName("Updated Case");
        updated.setPrice(new BigDecimal("39.99"));
        
        when(accessoryRepository.findById(1L)).thenReturn(Optional.of(accessory));
        when(accessoryRepository.save(any(Accessory.class))).thenReturn(updated);

        // Act
        Accessory result = accessoryService.updateAccessory(1L, updated);

        // Assert
        assertEquals("Updated Case", result.getName());
    }

    @Test
@Test
void testDeleteAccessory_ShouldDelete() {
    Long idToDelete = 1L;
    
    // Pas de when() ici - on appelle directement la méthode
    accessoryService.deleteAccessory(idToDelete);
    
    // On vérifie simplement que deleteById a été appelé
    verify(accessoryRepository, times(1)).deleteById(idToDelete);
}

    @Test
    void testSearchAccessories_ShouldReturnFilteredList() {
        // Arrange
        List<Accessory> accessories = Arrays.asList(accessory);
        when(accessoryRepository.findByNameContainingIgnoreCase("iPhone")).thenReturn(accessories);

        // Act
        List<Accessory> result = accessoryService.searchAccessories("iPhone");

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
    }
}