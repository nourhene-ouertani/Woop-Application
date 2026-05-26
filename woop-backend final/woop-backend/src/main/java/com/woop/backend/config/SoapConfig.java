package com.woop.backend.config;

import com.woop.backend.soap.*;
import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {

    @Autowired
    private Bus bus;

    @Autowired
    private RestaurantSoapService restaurantSoapService;

    @Autowired
    private CommandeSoapService commandeSoapService;

    @Autowired
    private PaiementSoapService paiementSoapService;

    @Autowired
    private LivraisonSoapService livraisonSoapService;

    @Bean
    public Endpoint restaurantEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, restaurantSoapService);
        endpoint.publish("/restaurant");
        return endpoint;
    }

    @Bean
    public Endpoint commandeEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, commandeSoapService);
        endpoint.publish("/commande");
        return endpoint;
    }

    @Bean
    public Endpoint paiementEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, paiementSoapService);
        endpoint.publish("/paiement");
        return endpoint;
    }

    @Bean
    public Endpoint livraisonEndpoint() {
        EndpointImpl endpoint = new EndpointImpl(bus, livraisonSoapService);
        endpoint.publish("/livraison");
        return endpoint;
    }
}
