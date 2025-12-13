package com.sweetshop.sweet_shop_backend.service;

import com.sweetshop.sweet_shop_backend.model.Sweet;
import com.sweetshop.sweet_shop_backend.repo.SweetRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SweetService {

    private final SweetRepository sweetRepository;

    public SweetService(SweetRepository sweetRepository) {
        this.sweetRepository = sweetRepository;
    }

    public Sweet addSweet(Sweet sweet) {
        return sweetRepository.save(sweet);
    }

    public List<Sweet> getAllSweets() {
        return sweetRepository.findAll();
    }

    public List<Sweet> search(String name, String category, Double minPrice, Double maxPrice) {

        if (name != null) return sweetRepository.findByNameContainingIgnoreCase(name);

        if (category != null) return sweetRepository.findByCategoryContainingIgnoreCase(category);

        if (minPrice != null && maxPrice != null)
            return sweetRepository.searchByPriceRange(minPrice, maxPrice);

        return List.of(); // empty
    }

    public Sweet updateSweet(Long id, Sweet updatedSweet) {
        return sweetRepository.findById(id).map(sweet -> {
            sweet.setName(updatedSweet.getName());
            sweet.setCategory(updatedSweet.getCategory());
            sweet.setPrice(updatedSweet.getPrice());
            sweet.setQuantity(updatedSweet.getQuantity());
            return sweetRepository.save(sweet);
        }).orElseThrow(() -> new RuntimeException("Sweet not found"));
    }

    public void deleteSweet(Long id) {
        sweetRepository.deleteById(id);
    }

    public Sweet purchaseSweet(Long id) {
        Sweet sweet = sweetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sweet not found"));

        if (sweet.getQuantity() <= 0)
            throw new RuntimeException("Out of stock");

        sweet.setQuantity(sweet.getQuantity() - 1);
        return sweetRepository.save(sweet);
    }

    public Sweet restockSweet(Long id, int amount) {
        Sweet sweet = sweetRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sweet not found"));

        sweet.setQuantity(sweet.getQuantity() + amount);
        return sweetRepository.save(sweet);
    }
}
