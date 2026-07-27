package com.gestion.gestion_commande7.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String numeroCommande;
    private Double montantTotal;
    private String statut;

    // ===== AJOUTER CES 3 CHAMPS =====
    private String description;
    private LocalDate dateCreation;
    private LocalDate dateLivraison;

    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;

    // ===== CONSTRUCTEURS =====
    public Commande() {}

    public Commande(String numeroCommande, Double montantTotal, String statut, Client client) {
        this.numeroCommande = numeroCommande;
        this.montantTotal = montantTotal;
        this.statut = statut;
        this.client = client;
        this.dateCreation = LocalDate.now();
    }

    // ===== GETTERS ET SETTERS =====
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNumeroCommande() { return numeroCommande; }
    public void setNumeroCommande(String numeroCommande) { this.numeroCommande = numeroCommande; }

    public Double getMontantTotal() { return montantTotal; }
    public void setMontantTotal(Double montantTotal) { this.montantTotal = montantTotal; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    // ===== AJOUTER CES GETTERS/SETTERS =====
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }

    public LocalDate getDateLivraison() { return dateLivraison; }
    public void setDateLivraison(LocalDate dateLivraison) { this.dateLivraison = dateLivraison; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }
}