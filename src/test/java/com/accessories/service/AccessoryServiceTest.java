package com.accessories.service;

import com.accessories.entity.Accessory;
import com.accessories.repository.AccessoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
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

    private Accessory testAccessory;

    @BeforeEach
    void setUp() {
        testAccessory = new Accessory();
        testAccessory.setId(1L);
        testAccessory.setName("Test Accessory");
        testAccessory.setPrice(new BigDecimal("29.99"));
        testAccessory.setType("Charger");
        testAccessory.setStock(25);
    }

    @Test
    void getAllAccessories() {
        List<Accessory> accessories = List.of(testAccessory);
        when(accessoryRepository.findAll()).thenReturn(accessories);

        List<Accessory> result = accessoryService.getAllAccessories();

        assertEquals(1, result.size());
        assertEquals("Test Accessory", result.get(0).getName());
        verify(accessoryRepository).findAll();
    }

    @Test
    void getAccessoryById_Found() {
        when(accessoryRepository.findById(1L)).thenReturn(Optional.of(testAccessory));

        Accessory result = accessoryService.getAccessoryById(1L);

        assertNotNull(result);
        assertEquals("Test Accessory", result.getName());
    }

    @Test
    void getAccessoryById_NotFound() {
        when(accessoryRepository.findById(999L)).thenReturn(Optional.empty());

        Accessory result = accessoryService.getAccessoryById(999L);

        assertNull(result);
    }

    @Test
    void createAccessory() {
        Accessory newAccessory = new Accessory();
        newAccessory.setName("New Accessory");
        Accessory saved = new Accessory();
        saved.setId(2L);
        saved.setName("New Accessory");
        when(accessoryRepository.save(any(Accessory.class))).thenReturn(saved);

        Accessory result = accessoryService.createAccessory(newAccessory);

        assertEquals(2L, result.getId());
        verify(accessoryRepository).save(newAccessory);
    }

    @Test
    void updateAccessory() {
        Accessory updateData = new Accessory();
        updateData.setName("Updated Name");
        updateData.setPrice(new BigDecimal("39.99"));

        when(accessoryRepository.findById(1L)).thenReturn(Optional.of(testAccessory));
        when(accessoryRepository.save(any(Accessory.class))).thenReturn(testAccessory);

        Accessory result = accessoryService.updateAccessory(1L, updateData);

        assertNotNull(result);
        assertEquals("Updated Name", result.getName());
        assertEquals(new BigDecimal("39.99"), result.getPrice());
        verify(accessoryRepository).save(testAccessory);
    }

    @Test
    void updateAccessory_NotFound() {
        Accessory updateData = new Accessory();
        when(accessoryRepository.findById(999L)).thenReturn(Optional.empty());

        Accessory result = accessoryService.updateAccessory(999L, updateData);

        assertNull(result);
    }

    @Test
    void deleteAccessory() {
        accessoryService.deleteAccessory(1L);

        verify(accessoryRepository).deleteById(1L);
    }
}
