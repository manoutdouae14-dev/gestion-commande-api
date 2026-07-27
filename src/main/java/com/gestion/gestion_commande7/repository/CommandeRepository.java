package com.gestion.gestion_commande7.repository;

import com.gestion.gestion_commande7.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {

    // ===== RECHERCHER LES COMMANDES D'UN CLIENT =====
    List<Commande> findByClientId(Long clientId);

    // ===== RECHERCHER LES COMMANDES D'UN CLIENT TRIÉES PAR DATE =====
    // Utilise "dateCreation" (le nom du champ dans la classe Commande)
    List<Commande> findByClientIdOrderByDateCreationDesc(Long clientId);
}