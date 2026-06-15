package com.accessories.controller;

import com.accessories.entity.Brand;
import com.accessories.service.BrandService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BrandController.class)
class BrandControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private BrandService brandService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllBrands_ReturnsList() throws Exception {
        List<Brand> brands = Collections.singletonList(createTestBrand(1L));
        when(brandService.getAllBrands()).thenReturn(brands);

        mockMvc.perform(get("/api/brands"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(1));

        verify(brandService).getAllBrands();
    }

    @Test
    void getBrandById_Found() throws Exception {
        Brand brand = createTestBrand(1L);
        when(brandService.getBrandById(1L)).thenReturn(brand);

        mockMvc.perform(get("/api/brands/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));

        verify(brandService).getBrandById(1L);
    }

    @Test
    void getBrandById_NotFound() throws Exception {
        when(brandService.getBrandById(999L)).thenReturn(null);

        mockMvc.perform(get("/api/brands/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void createBrand() throws Exception {
        Brand newBrand = createTestBrand(null);
        Brand savedBrand = createTestBrand(1L);
        when(brandService.createBrand(any(Brand.class))).thenReturn(savedBrand);

        mockMvc.perform(post("/api/brands")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newBrand)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));

        verify(brandService).createBrand(any(Brand.class));
    }

    @Test
    void updateBrand() throws Exception {
        Brand updatedBrand = createTestBrand(1L);
        updatedBrand.setName("Updated Brand");
        when(brandService.updateBrand(eq(1L), any(Brand.class))).thenReturn(updatedBrand);

        mockMvc.perform(put("/api/brands/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updatedBrand)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Brand"));
    }

    @Test
    void deleteBrand() throws Exception {
        mockMvc.perform(delete("/api/brands/1"))
                .andExpect(status().isNoContent());

        verify(brandService).deleteBrand(1L);
    }

    private Brand createTestBrand(Long id) {
        Brand brand = new Brand();
        brand.setId(id);
        brand.setName("Samsung");
        brand.setCountry("South Korea");
        return brand;
    }
}
