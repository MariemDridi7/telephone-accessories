package com.accessories.controller;

import com.accessories.entity.Accessory;
import com.accessories.service.AccessoryService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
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

    @Test
    void getAllAccessories_ReturnsList() throws Exception {
        List<Accessory> accessories = Collections.singletonList(createTestAccessory(1L));
        when(accessoryService.getAllAccessories()).thenReturn(accessories);

        mockMvc.perform(get("/api/accessories"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));

        verify(accessoryService).getAllAccessories();
    }

    @Test
    void getAccessoryById_Found() throws Exception {
        Accessory accessory = createTestAccessory(1L);
        when(accessoryService.getAccessoryById(1L)).thenReturn(accessory);

        mockMvc.perform(get("/api/accessories/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(accessoryService).getAccessoryById(1L);
    }

    @Test
    void getAccessoryById_NotFound() throws Exception {
        when(accessoryService.getAccessoryById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/accessories/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createAccessory() throws Exception {
        Accessory newAccessory = createTestAccessory(null);
        Accessory savedAccessory = createTestAccessory(1L);
        when(accessoryService.createAccessory(any(Accessory.class))).thenReturn(savedAccessory);

        mockMvc.perform(post("/api/accessories")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newAccessory)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));

        verify(accessoryService).createAccessory(any(Accessory.class));
    }

    @Test
    void updateAccessory() throws Exception {
        Accessory updatedAccessory = createTestAccessory(1L);
        updatedAccessory.setName("Updated Name");
        when(accessoryService.updateAccessory(eq(1L), any(Accessory.class))).thenReturn(updatedAccessory);

        mockMvc.perform(put("/api/accessories/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedAccessory)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Name"));
    }

    @Test
    void deleteAccessory() throws Exception {
        mockMvc.perform(delete("/api/accessories/1"))
                .andExpect(status().isNoContent());

        verify(accessoryService).deleteAccessory(1L);
    }

    private Accessory createTestAccessory(Long id) {
        Accessory accessory = new Accessory();
        accessory.setId(id);
        accessory.setName("Test Phone Case");
        accessory.setPrice(new BigDecimal("19.99"));
        accessory.setType("Case");
        accessory.setStock(50);
        return accessory;
    }
}
