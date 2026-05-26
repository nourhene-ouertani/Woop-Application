package com.woop.backend.soap;

import com.woop.backend.model.MenuItem;
import com.woop.backend.model.Restaurant;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService(name = "RestaurantService", targetNamespace = "http://woop.com/soap/restaurant")
public interface RestaurantSoapService {

    @WebMethod(operationName = "getAllRestaurants")
    List<Restaurant> getAllRestaurants();

    @WebMethod(operationName = "getRestaurantById")
    Restaurant getRestaurantById(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "getMenuByRestaurant")
    List<MenuItem> getMenuByRestaurant(@WebParam(name = "restaurantId") Long restaurantId);

    @WebMethod(operationName = "getRestaurantsByCategorie")
    List<Restaurant> getRestaurantsByCategorie(@WebParam(name = "categorie") String categorie);
}
