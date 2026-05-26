package com.woop.backend.config;

import com.woop.backend.model.*;
import com.woop.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private RestaurantRepository restaurantRepo;
    @Autowired private MenuItemRepository menuItemRepo;
    @Autowired private LivreurRepository livreurRepo;

    @Override
    public void run(String... args) throws Exception {

        // ===== RESTAURANTS =====
        Restaurant r1 = new Restaurant();
        r1.setNom("Pizza Palace");
        r1.setCategorie("Italienne");
        r1.setAdresse("12 Avenue Habib Bourguiba, Tunis");
        r1.setLatitude(36.8190);
        r1.setLongitude(10.1658);
        r1.setNote(4.5);
        r1.setDelaiLivraison(30);
        r1.setImageUrl("https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=400");

        Restaurant r2 = new Restaurant();
        r2.setNom("Burger Town");
        r2.setCategorie("Américaine");
        r2.setAdresse("5 Rue de Marseille, Tunis");
        r2.setLatitude(36.8065);
        r2.setLongitude(10.1815);
        r2.setNote(4.2);
        r2.setDelaiLivraison(25);
        r2.setImageUrl("https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400");

        Restaurant r3 = new Restaurant();
        r3.setNom("Sushi Zen");
        r3.setCategorie("Japonaise");
        r3.setAdresse("78 Rue Ibn Khaldoun, Tunis");
        r3.setLatitude(36.8500);
        r3.setLongitude(10.1700);
        r3.setNote(4.8);
        r3.setDelaiLivraison(40);
        r3.setImageUrl("https://images.unsplash.com/photo-1553621042-f6e147245754?w=400");

        Restaurant r4 = new Restaurant();
        r4.setNom("Tacos Express");
        r4.setCategorie("Mexicaine");
        r4.setAdresse("22 Rue de la Liberté, Tunis");
        r4.setLatitude(36.8340);
        r4.setLongitude(10.1560);
        r4.setNote(4.0);
        r4.setDelaiLivraison(20);
        r4.setImageUrl("https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400");

        restaurantRepo.saveAll(List.of(r1, r2, r3, r4));

        // ===== MENU ITEMS =====
        menuItemRepo.saveAll(List.of(
            createItem("Pizza Margherita", "Tomate, mozzarella, basilic", 18.0, r1),
            createItem("Pizza 4 Fromages", "Mozzarella, gorgonzola, parmesan, chèvre", 22.0, r1),
            createItem("Pizza Pepperoni", "Tomate, mozzarella, pepperoni", 24.0, r1),
            createItem("Classic Burger", "Boeuf, fromage, salade, tomate", 15.0, r2),
            createItem("Double Smash", "Double boeuf, bacon, cheddar fondu", 22.0, r2),
            createItem("Chicken Crispy", "Poulet frit, coleslaw, cornichons", 17.0, r2),
            createItem("Sushi Salmon Roll (8 pcs)", "Saumon, avocat, fromage frais", 28.0, r3),
            createItem("California Roll (8 pcs)", "Crabe, avocat, concombre", 24.0, r3),
            createItem("Plateau Mixte (20 pcs)", "Sélection du chef", 55.0, r3),
            createItem("Tacos Poulet", "Poulet grillé, fromage, sauce", 12.0, r4),
            createItem("Tacos Viande Hachée", "Boeuf, poivrons, oignons", 13.0, r4),
            createItem("Burrito Complet", "Riz, haricots, poulet, guacamole", 18.0, r4)
        ));

        // ===== LIVREURS =====
        livreurRepo.saveAll(List.of(
            createLivreur("Ahmed Ben Salem", "+216 25 123 456", 36.8200, 10.1660),
            createLivreur("Sami Trabelsi", "+216 98 765 432", 36.8100, 10.1800),
            createLivreur("Ons Mansouri", "+216 55 321 654", 36.8400, 10.1720),
            createLivreur("Khalil Jrad", "+216 22 987 123", 36.8300, 10.1600)
        ));

        System.out.println("✅ Données initiales chargées : " +
            restaurantRepo.count() + " restaurants, " +
            menuItemRepo.count() + " plats, " +
            livreurRepo.count() + " livreurs");
    }

    private MenuItem createItem(String nom, String description, Double prix, Restaurant restaurant) {
        MenuItem item = new MenuItem();
        item.setNom(nom);
        item.setDescription(description);
        item.setPrix(prix);
        item.setRestaurant(restaurant);
        return item;
    }

    private Livreur createLivreur(String nom, String telephone, Double lat, Double lng) {
        Livreur l = new Livreur();
        l.setNom(nom);
        l.setTelephone(telephone);
        l.setLatitude(lat);
        l.setLongitude(lng);
        l.setDisponible(true);
        return l;
    }
}
