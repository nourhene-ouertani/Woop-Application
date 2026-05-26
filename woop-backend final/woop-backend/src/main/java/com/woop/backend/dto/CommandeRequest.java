package com.woop.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class CommandeRequest {
    private String clientNom;
    private String clientTelephone;
    private String adresseLivraison;
    private Double latitudeLivraison;
    private Double longitudeLivraison;
    private Long restaurantId;
    private List<Long> menuItemIds;
    private String methodePaiement; // CARTE, ESPECES, PAYPAL
}
