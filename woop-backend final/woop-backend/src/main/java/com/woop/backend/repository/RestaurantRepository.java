package com.woop.backend.repository;

import com.woop.backend.model.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {
    List<Restaurant> findByCategorieIgnoreCase(String categorie);
    List<Restaurant> findByNomContainingIgnoreCase(String nom);
}
