package com.woop.backend.soap;

import com.woop.backend.model.Commande;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService(name = "CommandeService", targetNamespace = "http://woop.com/soap/commande")
public interface CommandeSoapService {

    @WebMethod(operationName = "passerCommande")
    Commande passerCommande(
        @WebParam(name = "clientNom") String clientNom,
        @WebParam(name = "clientTelephone") String clientTelephone,
        @WebParam(name = "adresseLivraison") String adresseLivraison,
        @WebParam(name = "latitudeLivraison") Double latitudeLivraison,
        @WebParam(name = "longitudeLivraison") Double longitudeLivraison,
        @WebParam(name = "restaurantId") Long restaurantId,
        @WebParam(name = "menuItemIds") List<Long> menuItemIds
    );

    @WebMethod(operationName = "getCommandeById")
    Commande getCommandeById(@WebParam(name = "id") Long id);

    @WebMethod(operationName = "getCommandesByClient")
    List<Commande> getCommandesByClient(@WebParam(name = "telephone") String telephone);

    @WebMethod(operationName = "updateStatutCommande")
    Commande updateStatutCommande(
        @WebParam(name = "commandeId") Long commandeId,
        @WebParam(name = "nouveauStatut") String nouveauStatut
    );

    @WebMethod(operationName = "annulerCommande")
    boolean annulerCommande(@WebParam(name = "commandeId") Long commandeId);
}
