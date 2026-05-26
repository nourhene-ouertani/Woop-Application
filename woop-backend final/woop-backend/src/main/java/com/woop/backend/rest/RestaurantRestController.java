package com.woop.backend.rest;

import com.woop.backend.model.MenuItem;
import com.woop.backend.model.Restaurant;
import com.woop.backend.repository.MenuItemRepository;
import com.woop.backend.repository.RestaurantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class RestaurantRestController {

    @Autowired private RestaurantRepository restaurantRepo;
    @Autowired private MenuItemRepository menuItemRepo;

    // GET /api/restaurants - liste tous les restaurants
    @GetMapping("/restaurants")
    public ResponseEntity<List<Restaurant>> getAllRestaurants(
            @RequestParam(required = false) String categorie,
            @RequestParam(required = false) String search) {

        List<Restaurant> restaurants;
        if (categorie != null && !categorie.isBlank()) {
            restaurants = restaurantRepo.findByCategorieIgnoreCase(categorie);
        } else if (search != null && !search.isBlank()) {
            restaurants = restaurantRepo.findByNomContainingIgnoreCase(search);
        } else {
            restaurants = restaurantRepo.findAll();
        }
        return ResponseEntity.ok(restaurants);
    }

    // GET /api/restaurants/{id}
    @GetMapping("/restaurants/{id}")
    public ResponseEntity<Restaurant> getRestaurant(@PathVariable Long id) {
        return restaurantRepo.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // GET /api/restaurants/{id}/menu
    @GetMapping("/restaurants/{id}/menu")
    public ResponseEntity<List<MenuItem>> getMenu(@PathVariable Long id) {
        return ResponseEntity.ok(menuItemRepo.findByRestaurantId(id));
    }
}
