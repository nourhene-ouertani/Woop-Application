package com.woop.backend.rest;

import com.woop.backend.model.Livraison;
import com.woop.backend.model.Livreur;
import com.woop.backend.soap.LivraisonSoapService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class LivraisonRestController {

    @Autowired private LivraisonSoapService livraisonService;

    // GET /api/livreurs/disponibles
    @GetMapping("/livreurs/disponibles")
    public ResponseEntity<List<Livreur>> getLivreursDisponibles() {
        return ResponseEntity.ok(livraisonService.getLivreursDisponibles());
    }

    // PATCH /api/livraisons/{id}/position - mise à jour position livreur (temps réel)
    @PatchMapping("/livraisons/{id}/position")
    public ResponseEntity<Livraison> updatePosition(
            @PathVariable Long id,
            @RequestBody Map<String, Double> coords) {
        try {
            Livraison livraison = livraisonService.updatePositionLivreur(
                id, coords.get("latitude"), coords.get("longitude")
            );
            return ResponseEntity.ok(livraison);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // PATCH /api/livraisons/{id}/confirmer
    @PatchMapping("/livraisons/{id}/confirmer")
    public ResponseEntity<Livraison> confirmerLivraison(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(livraisonService.confirmerLivraison(id));
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
