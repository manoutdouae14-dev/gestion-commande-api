package com.gestion.gestion_commande7.service;

import com.gestion.gestion_commande7.model.Client;
import com.gestion.gestion_commande7.repository.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public List<Client> getAllClients() {
        return clientRepository.findAll();
    }

    public Client getClientById(Long id) {
        Optional<Client> client = clientRepository.findById(id);
        return client.orElse(null);
    }

    // ✅ RECHERCHE : commence par (préféré pour les lettres)
    public List<Client> searchClients(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllClients();
        }
        return clientRepository.searchClientsStartingWith(keyword.trim());
    }

    // ✅ RECHERCHE : contient (pour les mots complets)
    public List<Client> searchClientsContaining(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllClients();
        }
        return clientRepository.searchClientsContaining(keyword.trim());
    }

    public Client saveClient(Client client) {
        return clientRepository.save(client);
    }

    public Client updateClient(Long id, Client client) {
        Client existingClient = getClientById(id);
        if (existingClient != null) {
            client.setId(id);
            return clientRepository.save(client);
        }
        return null;
    }

    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }

    public long countClients() {
        return clientRepository.count();
    }
}