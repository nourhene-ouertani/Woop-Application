package com.woop.backend.soap;

import com.woop.backend.model.Paiement;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

@WebService(name = "PaiementService", targetNamespace = "http://woop.com/soap/paiement")
public interface PaiementSoapService {

    @WebMethod(operationName = "effectuerPaiement")
    Paiement effectuerPaiement(
        @WebParam(name = "commandeId") Long commandeId,
        @WebParam(name = "methodePaiement") String methodePaiement
    );

    @WebMethod(operationName = "getPaiementByCommande")
    Paiement getPaiementByCommande(@WebParam(name = "commandeId") Long commandeId);

    @WebMethod(operationName = "rembourserPaiement")
    boolean rembourserPaiement(@WebParam(name = "paiementId") Long paiementId);
}
