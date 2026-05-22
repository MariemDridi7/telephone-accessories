package com.accessories.controller;

import com.accessories.entity.Accessory;
import com.accessories.service.AccessoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/accessories")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"})
public class AccessoryController {
    
    @Autowired
    private AccessoryService accessoryService;
    
    @GetMapping
    public ResponseEntity<List<Accessory>> getAllAccessories() {
        return ResponseEntity.ok(accessoryService.getAllAccessories());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Accessory> getAccessoryById(@PathVariable Long id) {
        Accessory accessory = accessoryService.getAccessoryById(id);
        return accessory != null ? ResponseEntity.ok(accessory) : ResponseEntity.notFound().build();
    }
    
    @PostMapping
    public ResponseEntity<Accessory> createAccessory(@RequestBody Accessory accessory) {
        return new ResponseEntity<>(accessoryService.createAccessory(accessory), HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Accessory> updateAccessory(@PathVariable Long id, @RequestBody Accessory accessory) {
        Accessory updated = accessoryService.updateAccessory(id, accessory);
        return updated != null ? ResponseEntity.ok(updated) : ResponseEntity.notFound().build();
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAccessory(@PathVariable Long id) {
        accessoryService.deleteAccessory(id);
        return ResponseEntity.noContent().build();
    }
    
    @GetMapping("/search")
    public ResponseEntity<List<Accessory>> searchAccessories(@RequestParam String keyword) {
        return ResponseEntity.ok(accessoryService.searchAccessories(keyword));
    }
    
    @GetMapping("/brand/{brandId}")
    public ResponseEntity<List<Accessory>> getByBrand(@PathVariable Long brandId) {
        return ResponseEntity.ok(accessoryService.getAccessoriesByBrand(brandId));
    }
    
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Accessory>> getByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(accessoryService.getAccessoriesByCategory(categoryId));
    }
    
    @GetMapping("/price")
    public ResponseEntity<List<Accessory>> getByPriceRange(
            @RequestParam BigDecimal min, 
            @RequestParam BigDecimal max) {
        return ResponseEntity.ok(accessoryService.getAccessoriesByPriceRange(min, max));
    }
}