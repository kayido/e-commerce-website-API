package com.example.tp_security_api.service;

import com.example.tp_security_api.model.Order;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // Tu peux ajouter des méthodes custom si besoin, ex :
    // List<Order> findByNumOrder(String numOrder);
    List<Order> findByUtilisateurId(Long utilisateurId);
}
