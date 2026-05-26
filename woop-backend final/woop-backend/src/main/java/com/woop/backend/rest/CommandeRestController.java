package com.woop.backend.rest;

import com.woop.backend.dto.CommandeRequest;
import com.woop.backend.dto.CommandeResponse;
import com.woop.backend.model.Commande;
import com.woop.backend.model.Livraison;
import com.woop.backend.model.Paiement;
import com.woop.backend.soap.CommandeSoapService;
import com.woop.backend.soap.LivraisonSoapService;
import com.woop.backend.soap.PaiementSoapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class CommandeRestController {

    @Autowired private CommandeSoapService commandeService;
    @Autowired private PaiementSoapService paiementService;
    @Autowired private LivraisonSoapService livraisonService;

    /**
     * POST /api/orders
     * Flux complet : commander → payer → assigner livreur
     */
    @PostMapping("/orders")
    public ResponseEntity<CommandeResponse> passerCommande(@RequestBody CommandeRequest request) {
        try {
            // 1. Créer la commande
            Commande commande = commandeService.passerCommande(
                request.getClientNom(),
                request.getClientTelephone(),
                request.getAdresseLivraison(),
                request.getLatitudeLivraison(),
                request.getLongitudeLivraison(),
                request.getRestaurantId(),
                request.getMenuItemIds()
            );

            // 2. Effectuer le paiement automatiquement
            Paiement paiement = paiementService.effectuerPaiement(
                commande.getId(),
                request.getMethodePaiement() != null ? request.getMethodePaiement() : "CARTE"
            );

            // 3. Assigner un livreur (event-driven simulé)
            Livraison livraison = livraisonService.assignerLivreur(commande.getId());

            // 4. Retourner la réponse complète
            CommandeResponse response = new CommandeResponse();
            response.setCommandeId(commande.getId());
            response.setStatut(commande.getStatut());
            response.setMontantTotal(commande.getMontantTotal());
            response.setTransactionId(paiement.getTransactionId());
            response.setLivreurNom(livraison.getLivreur().getNom());
            response.setLivreurTelephone(livraison.getLivreur().getTelephone());
            response.setTempsEstimeMinutes(livraison.getTempsEstimeMinutes());
            response.setMessage("Commande passée avec succès ! Votre livreur est en route.");

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            CommandeResponse error = new CommandeResponse();
            error.setMessage("Erreur : " + e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }

    // GET /api/orders/{id}
    @GetMapping("/orders/{id}")
    public ResponseEntity<Commande> getCommande(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(commandeService.getCommandeById(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // GET /api/orders?telephone=XXX
    @GetMapping("/orders")
    public ResponseEntity<List<Commande>> getCommandesClient(
            @RequestParam(required = false) String telephone) {
        if (telephone != null) {
            return ResponseEntity.ok(commandeService.getCommandesByClient(telephone));
        }
        return ResponseEntity.badRequest().build();
    }

    // GET /api/orders/{id}/livraison
    @GetMapping("/orders/{id}/livraison")
    public ResponseEntity<Livraison> getLivraison(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(livraisonService.getLivraisonByCommande(id));
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /api/orders/{id}/cancel
    @PatchMapping("/orders/{id}/cancel")
    public ResponseEntity<String> annulerCommande(@PathVariable Long id) {
        boolean ok = commandeService.annulerCommande(id);
        return ok ? ResponseEntity.ok("Commande annulée") : ResponseEntity.badRequest().body("Impossible d'annuler");
    }
}
