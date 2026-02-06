package com.example.tp_security_api.model;

public class StoreProductDTO {
    private int produit;
    private int storeId;
    private int quantite;

    
    public StoreProductDTO(int quantite, int produit,  int storeId){
        this.quantite = quantite;
        this.produit = produit;
        this.storeId = storeId;
    }
    
    
    public StoreProductDTO(){}
    // Getters et Setters
    public int getProduct() {
        return produit;
    }

    public void setProduct(int produit) {
        this.produit = produit;
    }

    public int getStoreId() {
        return storeId;
    }

    public void setStoreId(int storeId) {
        this.storeId = storeId;
    }

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }
}