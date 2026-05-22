// service/AccessoryServiceTest.java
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
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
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
        accessory.setPrice(new BigDecimal("19.99"));
        accessory.setStock(100);
    }
    
    @Test
    void getAccessoryById_ShouldReturnAccessory_WhenExists() {
        when(accessoryRepository.findById(1L)).thenReturn(Optional.of(accessory));
        
        Accessory found = accessoryService.getAccessoryById(1L);
        
        assertNotNull(found);
        assertEquals("iPhone Case", found.getName());
        verify(accessoryRepository, times(1)).findById(1L);
    }
    
    @Test
    void createAccessory_ShouldSaveAndReturnAccessory() {
        when(accessoryRepository.save(accessory)).thenReturn(accessory);
        
        Accessory created = accessoryService.createAccessory(accessory);
        
        assertNotNull(created);
        verify(accessoryRepository, times(1)).save(accessory);
    }
}