package com.example.tp_security_api.model;



public class ProductDTO {
    private int id;
    private String name;
    private Double price;
    private int subcategoryId; 
    private String description;
    private String state;
    
    public ProductDTO (Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.price = product.getPrice();
        this.subcategoryId = product.getSubcategory().getId();
        this.state = product.getState();
    }

    
    public ProductDTO (String name, String description, String state, double price, int subcategory_id) {
        this.name = name;
        this.description = description;
        this.state = state;
        this.price = price;
        this.subcategoryId = subcategory_id;
    }
    
    public ProductDTO(){
    }
    
    // Getters OBLIGATOIRES pour Jackson
    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public String getDescription() {
        return this.description;
    }
    
    public String getState() {
        return this.state;
    }
    
    public int getSubcategoryId() {
        return this.subcategoryId;
    }
    
    public double getPrice(){
        return price;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public void setSubcategoryId(int subcategory) {
        this.subcategoryId = subcategory;
    }
}