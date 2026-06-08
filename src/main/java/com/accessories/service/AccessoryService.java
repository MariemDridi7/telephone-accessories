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
    
    /**
     * Récupère un accessoire par son ID
     * @param id L'ID de l'accessoire
     * @return L'accessoire trouvé
     * @throws RuntimeException si l'accessoire n'existe pas
     */
    @Cacheable(value = "accessories", key = "#id")
    public Accessory getAccessoryById(Long id) {
        return accessoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Accessory not found with id: " + id));
    }
    
    /**
     * Récupère tous les accessoires
     * @return Liste de tous les accessoires
     */
    @Cacheable(value = "allAccessories")
    public List<Accessory> getAllAccessories() {
        return accessoryRepository.findAll();
    }
    
    /**
     * Crée un nouvel accessoire
     * @param accessory L'accessoire à créer
     * @return L'accessoire créé avec son ID généré
     */
    @CacheEvict(value = "allAccessories", allEntries = true)
    public Accessory createAccessory(Accessory accessory) {
        return accessoryRepository.save(accessory);
    }
    
    /**
     * Met à jour un accessoire existant
     * @param id L'ID de l'accessoire à modifier
     * @param accessoryDetails Les nouvelles données
     * @return L'accessoire mis à jour
     * @throws RuntimeException si l'accessoire n'existe pas
     */
    @CacheEvict(value = {"accessories", "allAccessories"}, allEntries = true)
    public Accessory updateAccessory(Long id, Accessory accessoryDetails) {
        Accessory accessory = accessoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Accessory not found with id: " + id));
        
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
    
    /**
     * Supprime un accessoire par son ID
     * @param id L'ID de l'accessoire à supprimer
     * @throws RuntimeException si l'accessoire n'existe pas
     */
    @CacheEvict(value = {"accessories", "allAccessories"}, allEntries = true)
    public void deleteAccessory(Long id) {
        if (!accessoryRepository.existsById(id)) {
            throw new RuntimeException("Accessory not found with id: " + id);
        }
        accessoryRepository.deleteById(id);
    }
    
    /**
     * Récupère les accessoires par marque
     * @param brandId L'ID de la marque
     * @return Liste des accessoires de la marque
     */
    public List<Accessory> getAccessoriesByBrand(Long brandId) {
        return accessoryRepository.findByBrandId(brandId);
    }
    
    /**
     * Récupère les accessoires par catégorie
     * @param categoryId L'ID de la catégorie
     * @return Liste des accessoires de la catégorie
     */
    public List<Accessory> getAccessoriesByCategory(Long categoryId) {
        return accessoryRepository.findByCategoryId(categoryId);
    }
    
    /**
     * Récupère les accessoires par fourchette de prix
     * @param min Prix minimum
     * @param max Prix maximum
     * @return Liste des accessoires dans la fourchette de prix
     */
    public List<Accessory> getAccessoriesByPriceRange(BigDecimal min, BigDecimal max) {
        return accessoryRepository.findByPriceBetween(min, max);
    }
    
    /**
     * Recherche des accessoires par mot-clé
     * @param keyword Le mot-clé de recherche
     * @return Liste des accessoires contenant le mot-clé
     */
    public List<Accessory> searchAccessories(String keyword) {
        return accessoryRepository.findByNameContainingIgnoreCase(keyword);
    }
}