package com.woop.backend.soap;

import com.woop.backend.model.Commande;
import com.woop.backend.model.Paiement;
import com.woop.backend.repository.CommandeRepository;
import com.woop.backend.repository.PaiementRepository;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@WebService(
    endpointInterface = "com.woop.backend.soap.PaiementSoapService",
    serviceName = "PaiementService",
    targetNamespace = "http://woop.com/soap/paiement"
)
public class PaiementSoapServiceImpl implements PaiementSoapService {

    @Autowired private PaiementRepository paiementRepo;
    @Autowired private CommandeRepository commandeRepo;

    @Override
    public Paiement effectuerPaiement(Long commandeId, String methodePaiement) {
        Commande commande = commandeRepo.findById(commandeId)
            .orElseThrow(() -> new RuntimeException("Commande introuvable"));

        // Simulation de paiement (toujours accepté dans ce contexte)
        Paiement paiement = new Paiement();
        paiement.setCommande(commande);
        paiement.setMontant(commande.getMontantTotal());
        paiement.setMethodePaiement(methodePaiement);
        paiement.setStatut("ACCEPTE");

        paiement = paiementRepo.save(paiement);

        // Mettre à jour le statut de la commande
        commande.setStatut("PAYEE");
        commandeRepo.save(commande);

        return paiement;
    }

    @Override
    public Paiement getPaiementByCommande(Long commandeId) {
        return paiementRepo.findByCommandeId(commandeId)
            .orElseThrow(() -> new RuntimeException("Paiement introuvable pour la commande : " + commandeId));
    }

    @Override
    public boolean rembourserPaiement(Long paiementId) {
        Paiement paiement = paiementRepo.findById(paiementId)
            .orElseThrow(() -> new RuntimeException("Paiement introuvable"));
        if ("ACCEPTE".equals(paiement.getStatut())) {
            paiement.setStatut("REMBOURSE");
            paiementRepo.save(paiement);
            return true;
        }
        return false;
    }
}
