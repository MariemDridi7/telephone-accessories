package com.accessories.repository;

import com.accessories.entity.Accessory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface AccessoryRepository extends JpaRepository<Accessory, Long> {
    List<Accessory> findByBrandId(Long brandId);
    List<Accessory> findByCategoryId(Long categoryId);
    List<Accessory> findByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    List<Accessory> findByNameContainingIgnoreCase(String name);
}