package com.example.tp_security_api.service;


import com.example.tp_security_api.model.Product;
import com.example.tp_security_api.model.Store;
import com.example.tp_security_api.model.StoreProduct;
import com.example.tp_security_api.model.StoreProductDTO;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StoreProductService {
    @Autowired
    private StoreProductRepository storeProductRepository;

    @Autowired
    private StoreRepository storeRepository;
    
    @Autowired
    private ProductRepository ProductRepository;

    public List<StoreProduct> getAllStoreProducts() {
        return storeProductRepository.findAll();
    }

    public Optional<StoreProduct> getStoreProductById(int id) {
        return storeProductRepository.findById(id);
    }

    public StoreProduct saveStoreProduct(StoreProductDTO storeProductDTO) {
        
        Product product = ProductRepository.findById(storeProductDTO.getProduct())
             .orElseThrow(() -> new RuntimeException("Product "+ storeProductDTO.getProduct()+" not found"));
   
        
        StoreProduct storeProduct = new StoreProduct();
        storeProduct.setProduit(product);
        storeProduct.setQuantite(storeProductDTO.getQuantite());
        
        Store store = storeRepository.findById(storeProductDTO.getStoreId())
        .orElseThrow(() -> new RuntimeException("Store "+ storeProductDTO.getStoreId()+" not found"));
        
        storeProduct.setStore(store);
        
        return storeProductRepository.save(storeProduct);
    }

    public void deleteStoreProduct(int id) {
        storeProductRepository.deleteById(id);
    }
    
    @Transactional
    public StoreProduct incrementQuantity(int storeProductId, int amount) {
        StoreProduct storeProduct = storeProductRepository.findById(storeProductId)
                .orElseThrow(() -> new RuntimeException("StoreProduct " + storeProductId + " not found"));

        storeProduct.setQuantite(storeProduct.getQuantite() + amount);
        return storeProductRepository.save(storeProduct);
    }

    @Transactional
    public StoreProduct decrementQuantity(int storeProductId, int amount) {
        StoreProduct storeProduct = storeProductRepository.findById(storeProductId)
                .orElseThrow(() -> new RuntimeException("StoreProduct " + storeProductId + " not found"));

        int newQuantity = storeProduct.getQuantite() - amount;
        if (newQuantity < 0) {
            throw new RuntimeException("Quantity cannot be negative for StoreProduct " + storeProductId);
        }

        storeProduct.setQuantite(newQuantity);
        return storeProductRepository.save(storeProduct);
    }
}