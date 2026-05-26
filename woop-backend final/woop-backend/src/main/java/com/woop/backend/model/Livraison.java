package com.woop.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "livraisons")
@Data
@NoArgsConstructor
public class Livraison {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "commande_id")
    private Commande commande;

    @ManyToOne
    @JoinColumn(name = "livreur_id")
    private Livreur livreur;

    private String statut; // ASSIGNEE, EN_ROUTE, LIVREE

    private Double livreurLatitude;
    private Double livreurLongitude;

    @Column(name = "heure_debut")
    private LocalDateTime heureDebut;

    @Column(name = "heure_fin")
    private LocalDateTime heureFin;

    @Column(name = "temps_estime_minutes")
    private Integer tempsEstimeMinutes;

    @PrePersist
    public void prePersist() {
        this.heureDebut = LocalDateTime.now();
        if (this.statut == null) this.statut = "ASSIGNEE";
    }
}
