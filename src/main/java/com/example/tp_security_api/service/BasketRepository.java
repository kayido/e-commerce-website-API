
package com.example.tp_security_api.service;
import com.example.tp_security_api.model.Basket;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BasketRepository extends JpaRepository<Basket, Long> {
    void deleteByUtilisateurIdAndProductId(Long utilisateurId, Long productId);
    
     // Récupérer tous les produits d’un utilisateur
    List<Basket> findByUtilisateurId(Long utilisateurId);
}
