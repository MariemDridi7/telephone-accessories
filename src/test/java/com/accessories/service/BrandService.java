package com.accessories.service;

import com.accessories.entity.Brand;
import com.accessories.repository.BrandRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BrandService {
    
    @Autowired
    private BrandRepository brandRepository;
    
    @Cacheable(value = "brands")
    public List<Brand> getAllBrands() {
        return brandRepository.findAll();
    }
    
    @Cacheable(value = "brands", key = "#id")
    public Brand getBrandById(Long id) {
        return brandRepository.findById(id).orElse(null);
    }
    
    @CacheEvict(value = "brands", allEntries = true)
    public Brand createBrand(Brand brand) {
        return brandRepository.save(brand);
    }
    
    @CacheEvict(value = "brands", allEntries = true)
    public Brand updateBrand(Long id, Brand brandDetails) {
        Brand brand = brandRepository.findById(id).orElse(null);
        if (brand != null) {
            brand.setName(brandDetails.getName());
            brand.setCountry(brandDetails.getCountry());
            brand.setLogoUrl(brandDetails.getLogoUrl());
            return brandRepository.save(brand);
        }
        return null;
    }
    
    @CacheEvict(value = "brands", allEntries = true)
    public void deleteBrand(Long id) {
        brandRepository.deleteById(id);
    }
}