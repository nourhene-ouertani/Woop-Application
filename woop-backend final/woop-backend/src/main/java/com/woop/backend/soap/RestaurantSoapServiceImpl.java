package com.woop.backend.soap;

import com.woop.backend.model.MenuItem;
import com.woop.backend.model.Restaurant;
import com.woop.backend.repository.MenuItemRepository;
import com.woop.backend.repository.RestaurantRepository;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@WebService(
    endpointInterface = "com.woop.backend.soap.RestaurantSoapService",
    serviceName = "RestaurantService",
    targetNamespace = "http://woop.com/soap/restaurant"
)
public class RestaurantSoapServiceImpl implements RestaurantSoapService {

    @Autowired
    private RestaurantRepository restaurantRepo;

    @Autowired
    private MenuItemRepository menuItemRepo;

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepo.findAll();
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Restaurant introuvable : " + id));
    }

    @Override
    public List<MenuItem> getMenuByRestaurant(Long restaurantId) {
        return menuItemRepo.findByRestaurantId(restaurantId);
    }

    @Override
    public List<Restaurant> getRestaurantsByCategorie(String categorie) {
        return restaurantRepo.findByCategorieIgnoreCase(categorie);
    }
}
