package com.sweetshop.sweet_shop_backend.controller;

import com.sweetshop.sweet_shop_backend.model.Sweet;
import com.sweetshop.sweet_shop_backend.service.SweetService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sweets")
public class SweetController {

    private final SweetService sweetService;

    public SweetController(SweetService sweetService) {
        this.sweetService = sweetService;
    }

    // ADD SWEET (Admin only)
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    @PostMapping
    public Sweet addSweet(@RequestBody Sweet sweet) {
        return sweetService.addSweet(sweet);
    }

    // GET ALL SWEETS
    @GetMapping
    public ResponseEntity<List<Sweet>> getAll() {
        return ResponseEntity.ok(sweetService.getAllSweets());
    }

    // SEARCH SWEETS
    @GetMapping("/search")
    public ResponseEntity<List<Sweet>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice
    ) {
        return ResponseEntity.ok(sweetService.search(name, category, minPrice, maxPrice));
    }

    // UPDATE SWEET
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<Sweet> update(@PathVariable Long id, @RequestBody Sweet sweet) {
        return ResponseEntity.ok(sweetService.updateSweet(id, sweet));
    }

    // DELETE SWEET (ADMIN ONLY)
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        sweetService.deleteSweet(id);
        return ResponseEntity.ok("Sweet deleted");
    }

    // PURCHASE SWEET
    @PostMapping("/{id}/purchase")
    public ResponseEntity<Sweet> purchase(@PathVariable Long id) {
        return ResponseEntity.ok(sweetService.purchaseSweet(id));
    }

    // RESTOCK SWEET (ADMIN ONLY)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{id}/restock")
    public ResponseEntity<Sweet> restock(@PathVariable Long id, @RequestParam int amount) {
        return ResponseEntity.ok(sweetService.restockSweet(id, amount));
    }
}
