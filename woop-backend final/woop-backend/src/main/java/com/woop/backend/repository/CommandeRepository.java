package com.woop.backend.repository;

import com.woop.backend.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByClientTelephone(String telephone);
    List<Commande> findByStatut(String statut);
    List<Commande> findByRestaurantId(Long restaurantId);
}
