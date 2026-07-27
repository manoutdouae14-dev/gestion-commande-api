package com.gestion.gestion_commande7.controller;

import com.gestion.gestion_commande7.repository.ClientRepository;
import com.gestion.gestion_commande7.repository.CommandeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/stats")
public class StatsController {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private CommandeRepository commandeRepository;

    @GetMapping
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalClients = clientRepository.count();
        long totalCommandes = commandeRepository.count();
        double chiffreAffaires = commandeRepository.findAll().stream()
                .mapToDouble(c -> c.getMontantTotal() != null ? c.getMontantTotal() : 0)
                .sum();

        stats.put("totalClients", totalClients);
        stats.put("totalCommandes", totalCommandes);
        stats.put("chiffreAffaires", chiffreAffaires);

        System.out.println("📊 Stats calculées: Clients=" + totalClients + ", Commandes=" + totalCommandes + ", CA=" + chiffreAffaires);

        return stats;
    }
}