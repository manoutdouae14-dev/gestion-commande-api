package com.gestion.gestion_commande7.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "commande")
@Data
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "numero_commande")
    private String numeroCommande;

    @Column(name = "date_commande")
    private LocalDateTime dateCommande = LocalDateTime.now();

    @Column(name = "montant_total")
    private Double montantTotal;

    @Column(name = "statut")
    private String statut = "EN_COURS";

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
}