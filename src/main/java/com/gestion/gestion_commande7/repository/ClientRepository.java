package com.gestion.gestion_commande7.repository;

import com.gestion.gestion_commande7.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long> {

    // Recherche par nom (ignore la casse)
    List<Client> findByNomContainingIgnoreCase(String nom);
}