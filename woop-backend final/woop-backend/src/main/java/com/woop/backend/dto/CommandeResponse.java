package com.woop.backend.dto;

import lombok.Data;

@Data
public class CommandeResponse {
    private Long commandeId;
    private String statut;
    private Double montantTotal;
    private String transactionId;
    private String livreurNom;
    private String livreurTelephone;
    private Integer tempsEstimeMinutes;
    private String message;
}
