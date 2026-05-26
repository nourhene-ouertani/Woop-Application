package com.woop.backend.rest;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class InfoController {

    @GetMapping("/")
    public Map<String, String> info() {
        return Map.of(
            "app", "Woop Backend - Food Delivery SOA",
            "version", "1.0.0",
            "status", "running",
            "rest", "http://localhost:8080/api/restaurants",
            "soap_restaurant", "http://localhost:8080/soap/restaurant?wsdl",
            "soap_commande", "http://localhost:8080/soap/commande?wsdl",
            "soap_paiement", "http://localhost:8080/soap/paiement?wsdl",
            "soap_livraison", "http://localhost:8080/soap/livraison?wsdl",
            "h2_console", "http://localhost:8080/h2-console"
        );
    }

    @GetMapping("/api/health")
    public Map<String, String> health() {
        return Map.of("status", "UP", "message", "Woop backend opérationnel ✅");
    }
}
