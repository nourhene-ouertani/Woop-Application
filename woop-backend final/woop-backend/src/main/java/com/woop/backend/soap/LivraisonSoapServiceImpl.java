package com.woop.backend.soap;

import com.woop.backend.model.Commande;
import com.woop.backend.model.Livraison;
import com.woop.backend.model.Livreur;
import com.woop.backend.repository.CommandeRepository;
import com.woop.backend.repository.LivraisonRepository;
import com.woop.backend.repository.LivreurRepository;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@WebService(
    endpointInterface = "com.woop.backend.soap.LivraisonSoapService",
    serviceName = "LivraisonService",
    targetNamespace = "http://woop.com/soap/livraison"
)
public class LivraisonSoapServiceImpl implements LivraisonSoapService {

    @Autowired private LivraisonRepository livraisonRepo;
    @Autowired private CommandeRepository commandeRepo;
    @Autowired private LivreurRepository livreurRepo;

    @Override
    public Livraison assignerLivreur(Long commandeId) {
        Commande commande = commandeRepo.findById(commandeId)
            .orElseThrow(() -> new RuntimeException("Commande introuvable"));

        // Choisir un livreur disponible automatiquement
        List<Livreur> disponibles = livreurRepo.findByDisponibleTrue();
        if (disponibles.isEmpty()) {
            throw new RuntimeException("Aucun livreur disponible");
        }
        Livreur livreur = disponibles.get(0);
        livreur.setDisponible(false);
        livreurRepo.save(livreur);

        Livraison livraison = new Livraison();
        livraison.setCommande(commande);
        livraison.setLivreur(livreur);
        livraison.setLivreurLatitude(livreur.getLatitude());
        livraison.setLivreurLongitude(livreur.getLongitude());
        livraison.setStatut("ASSIGNEE");
        livraison.setTempsEstimeMinutes(commande.getRestaurant().getDelaiLivraison());

        commande.setStatut("EN_LIVRAISON");
        commande.setLivreur(livreur);
        commandeRepo.save(commande);

        return livraisonRepo.save(livraison);
    }

    @Override
    public Livraison getLivraisonByCommande(Long commandeId) {
        return livraisonRepo.findByCommandeId(commandeId)
            .orElseThrow(() -> new RuntimeException("Livraison introuvable pour commande : " + commandeId));
    }

    @Override
    public Livraison updatePositionLivreur(Long livraisonId, Double latitude, Double longitude) {
        Livraison livraison = livraisonRepo.findById(livraisonId)
            .orElseThrow(() -> new RuntimeException("Livraison introuvable"));
        livraison.setLivreurLatitude(latitude);
        livraison.setLivreurLongitude(longitude);
        livraison.setStatut("EN_ROUTE");
        return livraisonRepo.save(livraison);
    }

    @Override
    public Livraison confirmerLivraison(Long livraisonId) {
        Livraison livraison = livraisonRepo.findById(livraisonId)
            .orElseThrow(() -> new RuntimeException("Livraison introuvable"));

        livraison.setStatut("LIVREE");
        livraison.setHeureFin(LocalDateTime.now());

        // Libérer le livreur
        Livreur livreur = livraison.getLivreur();
        livreur.setDisponible(true);
        livreurRepo.save(livreur);

        // Mettre à jour commande
        Commande commande = livraison.getCommande();
        commande.setStatut("LIVREE");
        commandeRepo.save(commande);

        return livraisonRepo.save(livraison);
    }

    @Override
    public List<Livreur> getLivreursDisponibles() {
        return livreurRepo.findByDisponibleTrue();
    }
}
