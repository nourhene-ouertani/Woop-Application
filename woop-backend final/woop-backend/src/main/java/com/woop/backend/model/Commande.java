package com.woop.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "commandes")
@Data
@NoArgsConstructor
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientNom;
    private String clientTelephone;
    private String adresseLivraison;
    private Double latitudeLivraison;
    private Double longitudeLivraison;

    @ManyToOne
    @JoinColumn(name = "restaurant_id")
    private Restaurant restaurant;

    @ElementCollection
    @CollectionTable(name = "commande_items", joinColumns = @JoinColumn(name = "commande_id"))
    @Column(name = "menu_item_id")
    private List<Long> menuItemIds;

    private Double montantTotal;
    private String statut; // EN_ATTENTE, PAYEE, EN_PREPARATION, EN_LIVRAISON, LIVREE, ANNULEE

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @ManyToOne
    @JoinColumn(name = "livreur_id")
    private Livreur livreur;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        if (this.statut == null) this.statut = "EN_ATTENTE";
    }
}
