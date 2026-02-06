package com.example.tp_security_api.model;

public enum OrderStatus {
    PAID,        // Commande payée
    RETIRED,     // Commande retirée (click & collect par ex.)
    SHIPPING,    // En cours de livraison
    COMPLETED    // Commande terminée
}
