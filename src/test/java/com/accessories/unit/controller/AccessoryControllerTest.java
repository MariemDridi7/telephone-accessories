package com.accessories.unit.controller;
import static org.mockito.ArgumentMatchers.eq;
import com.accessories.controller.AccessoryController;
import com.accessories.entity.Accessory;
import com.accessories.service.AccessoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccessoryController.class)
class AccessoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AccessoryService accessoryService;

    @Autowired
    private ObjectMapper objectMapper;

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
    void testGetAllAccessories_ShouldReturnList() throws Exception {
        // Arrange
        List<Accessory> accessories = Arrays.asList(accessory);
        when(accessoryService.getAllAccessories()).thenReturn(accessories);

        // Act & Assert
        mockMvc.perform(get("/api/accessories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("DT[0].name").value("iPhone Case"))
                .andExpect(jsonPath("DT[0].price").value(29.99));
    }

    @Test
    void testGetAccessoryById_ShouldReturnAccessory() throws Exception {
        // Arrange
        when(accessoryService.updateAccessory(eq(1L), any(Accessory.class))).thenReturn(accessory);

        // Act & Assert
        mockMvc.perform(get("/api/accessories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPhone Case"));
    }

    @Test
    void testGetAccessoryById_WhenNotFound_ShouldReturn404() throws Exception {
        // Arrange
        when(accessoryService.getAccessoryById(eq(99L))).thenThrow(new RuntimeException("Accessory not found with id: 99"));

        // Act & Assert
        mockMvc.perform(get("/api/accessories/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testCreateAccessory_ShouldReturnCreated() throws Exception {
        // Arrange
        when(accessoryService.createAccessory(any(Accessory.class))).thenReturn(accessory);
        // Act & Assert
        mockMvc.perform(post("/api/accessories")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(accessory)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("iPhone Case"));
    }

    @Test
    void testUpdateAccessory_ShouldReturnUpdated() throws Exception {
        // Arrange
        when(accessoryService.updateAccessory(eq(1L), any(Accessory.class))).thenReturn(accessory);

        // Act & Assert
        mockMvc.perform(put("/api/accessories/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(accessory)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("iPhone Case"));
    }

    @Test
    void testDeleteAccessory_ShouldReturnNoContent() throws Exception {
        // Arrange
        doNothing().when(accessoryService).deleteAccessory(1L);

        // Act & Assert
        mockMvc.perform(delete("/api/accessories/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void testSearchAccessories_ShouldReturnFilteredList() throws Exception {
        // Arrange
        List<Accessory> accessories = Arrays.asList(accessory);
        when(accessoryService.searchAccessories("iPhone")).thenReturn(accessories);

        // Act & Assert
        mockMvc.perform(get("/api/accessories/search")
                .param("keyword", "iPhone"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("DT[0].name").value("iPhone Case"));
    }
}