package com.gestion.gestion_commande7.repository;

import com.gestion.gestion_commande7.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

    List<Commande> findByClientId(Long clientId);

    @Query("SELECT SUM(c.montantTotal) FROM Commande c")
    Double sumMontantTotal();
}