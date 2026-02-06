package com.example.tp_security_api.model;

import com.example.tp_security_api.model.Store;
import jakarta.persistence.*;

@Entity
public class StoreProduct {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;
    private int quantite;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;
    
    public StoreProduct(Store store,Product product, int qte){
        this.store = store;
        this.product = product;
        this.quantite = qte;
    }
    
    public StoreProduct(){}
    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Product getProduit() {
        return product;
    }

    public void setProduit(Product product) {
        this.product = product;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }

    public Store getStore() {
        return store;
    }

    public void setStore(Store store) {
        this.store = store;
    }
}