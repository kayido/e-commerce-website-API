package com.example.tp_security_api.service;

import com.example.tp_security_api.model.StoreProduct;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StoreProductRepository extends JpaRepository<StoreProduct, Integer> {
     // Retourne tous les StoreProduct liés à un Product donné
    List<StoreProduct> findByProductId(long productId);
}