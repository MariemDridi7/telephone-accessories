package com.accessories.service;

import com.accessories.entity.Accessory;
import com.accessories.repository.AccessoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class AccessoryService {
    
    @Autowired
    private AccessoryRepository accessoryRepository;
    
    @Cacheable(value = "accessories", key = "#id")
    public Accessory getAccessoryById(Long id) {
        return accessoryRepository.findById(id).orElse(null);
    }
    
    @Cacheable(value = "allAccessories")
    public List<Accessory> getAllAccessories() {
        return accessoryRepository.findAll();
    }
    
    @CacheEvict(value = "allAccessories", allEntries = true)
    public Accessory createAccessory(Accessory accessory) {
        return accessoryRepository.save(accessory);
    }
    
    @CacheEvict(value = {"accessories", "allAccessories"}, allEntries = true)
    public Accessory updateAccessory(Long id, Accessory accessoryDetails) {
        Accessory accessory = accessoryRepository.findById(id).orElse(null);
        if (accessory != null) {
            accessory.setName(accessoryDetails.getName());
            accessory.setPrice(accessoryDetails.getPrice());
            accessory.setType(accessoryDetails.getType());
            accessory.setStock(accessoryDetails.getStock());
            accessory.setDescription(accessoryDetails.getDescription());
            accessory.setImageUrl(accessoryDetails.getImageUrl());
            accessory.setCategory(accessoryDetails.getCategory());
            accessory.setBrand(accessoryDetails.getBrand());
            return accessoryRepository.save(accessory);
        }
        return null;
    }
    
    @CacheEvict(value = {"accessories", "allAccessories"}, allEntries = true)
    public void deleteAccessory(Long id) {
        accessoryRepository.deleteById(id);
    }
    
    public List<Accessory> getAccessoriesByBrand(Long brandId) {
        return accessoryRepository.findByBrandId(brandId);
    }
    
    public List<Accessory> getAccessoriesByCategory(Long categoryId) {
        return accessoryRepository.findByCategoryId(categoryId);
    }
    
    public List<Accessory> getAccessoriesByPriceRange(BigDecimal min, BigDecimal max) {
        return accessoryRepository.findByPriceBetween(min, max);
    }
    
    public List<Accessory> searchAccessories(String keyword) {
        return accessoryRepository.findByNameContainingIgnoreCase(keyword);
    }
}