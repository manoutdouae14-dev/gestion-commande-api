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

    public void deleteCommande(Long id) {
        commandeRepository.deleteById(id);
    }
    public Double getTotalChiffreAffaires() {
        Double total = commandeRepository.sumMontantTotal();
        return total != null ? total : 0.0;
    }
}