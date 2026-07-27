package com.gestion.gestion_commande7.service;

import com.gestion.gestion_commande7.model.Commande;
import com.gestion.gestion_commande7.repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommandeService {

    @Autowired
    private CommandeRepository commandeRepository;

    public List<Commande> getAllCommandes() {
        return commandeRepository.findAll();
    }

    public List<Commande> getCommandesByClient(Long clientId) {
        return commandeRepository.findByClientId(clientId);
    }

    public Commande saveCommande(Commande commande) {
        return commandeRepository.save(commande);
    }

    public Commande updateCommande(Long id, Commande commandeData) {
        Commande commande = commandeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Commande non trouvée avec l'id: " + id));

        commande.setNumeroCommande(commandeData.getNumeroCommande());
        commande.setMontantTotal(commandeData.getMontantTotal());
        commande.setStatut(commandeData.getStatut());
        commande.setDescription(commandeData.getDescription());
        commande.setDateCreation(commandeData.getDateCreation());
        commande.setDateLivraison(commandeData.getDateLivraison());

        if (commandeData.getClient() != null) {
            commande.setClient(commandeData.getClient());
        }

        return commandeRepository.save(commande);
    }

    public void deleteCommande(Long id) {
        commandeRepository.deleteById(id);
    }

    // ===== AJOUTER CES MÉTHODES =====
    public long countTotalCommandes() {
        return commandeRepository.count();
    }

    public double getTotalChiffreAffaires() {
        return commandeRepository.findAll().stream()
                .mapToDouble(c -> c.getMontantTotal() != null ? c.getMontantTotal() : 0)
                .sum();
    }
}