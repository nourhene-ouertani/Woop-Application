package com.woop.backend.soap;

import com.woop.backend.model.Livraison;
import com.woop.backend.model.Livreur;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import java.util.List;

@WebService(name = "LivraisonService", targetNamespace = "http://woop.com/soap/livraison")
public interface LivraisonSoapService {

    @WebMethod(operationName = "assignerLivreur")
    Livraison assignerLivreur(@WebParam(name = "commandeId") Long commandeId);

    @WebMethod(operationName = "getLivraisonByCommande")
    Livraison getLivraisonByCommande(@WebParam(name = "commandeId") Long commandeId);

    @WebMethod(operationName = "updatePositionLivreur")
    Livraison updatePositionLivreur(
        @WebParam(name = "livraisonId") Long livraisonId,
        @WebParam(name = "latitude") Double latitude,
        @WebParam(name = "longitude") Double longitude
    );

    @WebMethod(operationName = "confirmerLivraison")
    Livraison confirmerLivraison(@WebParam(name = "livraisonId") Long livraisonId);

    @WebMethod(operationName = "getLivreursDisponibles")
    List<Livreur> getLivreursDisponibles();
}
