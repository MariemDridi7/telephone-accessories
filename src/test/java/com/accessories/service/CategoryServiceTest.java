package com.accessories.service;

import com.accessories.entity.Category;
import com.accessories.repository.CategoryRepository;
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
class CategoryServiceTest {

    @Mock
    private CategoryRepository categoryRepository;

    @InjectMocks
    private CategoryService categoryService;

    private Category testCategory;

    @BeforeEach
    void setUp() {
        testCategory = new Category();
        testCategory.setId(1L);
        testCategory.setName("Chargers");
        testCategory.setDescription("Charging accessories");
    }

    @Test
    void getAllCategories() {
        List<Category> categories = List.of(testCategory);
        when(categoryRepository.findAll()).thenReturn(categories);

        List<Category> result = categoryService.getAllCategories();

        assertEquals(1, result.size());
        verify(categoryRepository).findAll();
    }

    @Test
    void getCategoryById_Found() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));

        Category result = categoryService.getCategoryById(1L);

        assertNotNull(result);
        assertEquals("Chargers", result.getName());
    }

    @Test
    void createCategory() {
        Category newCategory = new Category();
        newCategory.setName("New Category");
        Category saved = new Category();
        saved.setId(2L);
        saved.setName("New Category");
        when(categoryRepository.save(any(Category.class))).thenReturn(saved);

        Category result = categoryService.createCategory(newCategory);

        assertEquals(2L, result.getId());
        verify(categoryRepository).save(newCategory);
    }

    @Test
    void updateCategory() {
        Category updateData = new Category();
        updateData.setName("Updated Chargers");

        when(categoryRepository.findById(1L)).thenReturn(Optional.of(testCategory));
        when(categoryRepository.save(any(Category.class))).thenReturn(testCategory);

        Category result = categoryService.updateCategory(1L, updateData);

        assertNotNull(result);
        assertEquals("Updated Chargers", result.getName());
    }

    @Test
    void deleteCategory() {
        categoryService.deleteCategory(1L);

        verify(categoryRepository).deleteById(1L);
    }
}
