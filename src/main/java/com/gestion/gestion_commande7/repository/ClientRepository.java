package com.gestion.gestion_commande7.repository;

import com.gestion.gestion_commande7.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ClientRepository extends JpaRepository<Client, Long> {

    // ✅ RECHERCHE PAR DÉBUT DE MOT (COMMENCE PAR)
    @Query("SELECT c FROM Client c WHERE " +
            "LOWER(c.nom) LIKE LOWER(CONCAT(:keyword, '%')) OR " +
            "LOWER(c.prenom) LIKE LOWER(CONCAT(:keyword, '%')) OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT(:keyword, '%'))")
    List<Client> searchClientsStartingWith(@Param("keyword") String keyword);

    // ✅ RECHERCHE PAR CONTENU (CONTIENT)
    @Query("SELECT c FROM Client c WHERE " +
            "LOWER(c.nom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(c.prenom) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(c.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Client> searchClientsContaining(@Param("keyword") String keyword);
}