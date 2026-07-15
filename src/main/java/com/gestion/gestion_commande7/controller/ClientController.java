package com.gestion.gestion_commande7.controller;

import com.gestion.gestion_commande7.model.Client;
import com.gestion.gestion_commande7.repository.ClientRepository;
import com.gestion.gestion_commande7.service.CommandeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired  // ✅ AJOUTE CETTE LIGNE !
    private CommandeService commandeService;

    // GET /api/clients - Récupérer tous les clients
    @GetMapping
    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    // GET /api/clients/search?q=dupont - Rechercher un client
    @GetMapping("/search")
    public List<Client> searchClients(@RequestParam String q) {
        return clientRepository.findByNomContainingIgnoreCase(q);
    }

    // POST /api/clients - Ajouter un client
    @PostMapping
    public Client createClient(@RequestBody Client client) {
        return clientRepository.save(client);
    }

    // GET /api/clients/{id} - Récupérer un client par ID
    @GetMapping("/{id}")
    public Client getClientById(@PathVariable Long id) {
        return clientRepository.findById(id).orElse(null);
    }

    // PUT /api/clients/{id} - Modifier un client
    @PutMapping("/{id}")
    public Client updateClient(@PathVariable Long id, @RequestBody Client client) {
        client.setId(id);
        return clientRepository.save(client);
    }

    // DELETE /api/clients/{id} - Supprimer un client
    @DeleteMapping("/{id}")
    public void deleteClient(@PathVariable Long id) {
        clientRepository.deleteById(id);
    }

    // ✅ GET /api/clients/stats - Statistiques
    @GetMapping("/stats")
    public Map<String, Object> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalClients", clientRepository.count());
        stats.put("totalCommandes", commandeService.getAllCommandes().size());
        stats.put("chiffreAffaires", commandeService.getTotalChiffreAffaires());
        return stats;
    }
}