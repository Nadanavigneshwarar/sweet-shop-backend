package com.sweetshop.sweet_shop_backend.repo;

import com.sweetshop.sweet_shop_backend.model.Sweet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SweetRepository extends JpaRepository<Sweet, Long> {

    // SEARCH BY NAME
    List<Sweet> findByNameContainingIgnoreCase(String name);

    // SEARCH BY CATEGORY
    List<Sweet> findByCategoryContainingIgnoreCase(String category);

    // SEARCH BY PRICE RANGE
    @Query("SELECT s FROM Sweet s WHERE s.price BETWEEN :min AND :max")
    List<Sweet> searchByPriceRange(double min, double max);
}
