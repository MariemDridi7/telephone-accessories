package com.accessories.service;

import com.accessories.entity.Brand;
import com.accessories.repository.BrandRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BrandServiceTest {

    @Mock
    private BrandRepository brandRepository;

    @InjectMocks
    private BrandService brandService;

    private Brand testBrand;

    @BeforeEach
    void setUp() {
        testBrand = new Brand();
        testBrand.setId(1L);
        testBrand.setName("Apple");
        testBrand.setCountry("USA");
    }

    @Test
    void getAllBrands() {
        List<Brand> brands = List.of(testBrand);
        when(brandRepository.findAll()).thenReturn(brands);

        List<Brand> result = brandService.getAllBrands();

        assertEquals(1, result.size());
        verify(brandRepository).findAll();
    }

    @Test
    void getBrandById_Found() {
        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));

        Brand result = brandService.getBrandById(1L);

        assertNotNull(result);
        assertEquals("Apple", result.getName());
    }

    @Test
    void createBrand() {
        Brand newBrand = new Brand();
        newBrand.setName("New Brand");
        Brand saved = new Brand();
        saved.setId(2L);
        saved.setName("New Brand");
        when(brandRepository.save(any(Brand.class))).thenReturn(saved);

        Brand result = brandService.createBrand(newBrand);

        assertEquals(2L, result.getId());
        verify(brandRepository).save(newBrand);
    }

    @Test
    void updateBrand() {
        Brand updateData = new Brand();
        updateData.setName("Updated Apple");

        when(brandRepository.findById(1L)).thenReturn(Optional.of(testBrand));
        when(brandRepository.save(any(Brand.class))).thenReturn(testBrand);

        Brand result = brandService.updateBrand(1L, updateData);

        assertNotNull(result);
        assertEquals("Updated Apple", result.getName());
    }

    @Test
    void deleteBrand() {
        brandService.deleteBrand(1L);

        verify(brandRepository).deleteById(1L);
    }
}
