package com.example.tp_security_api.model;
import jakarta.persistence.*;

@Entity
@Table(name = "product")
public class Product {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String name;
    private String description;
    private double price;
    private String state;

    @ManyToOne
    @JoinColumn(name = "subcategory_id")
    private Subcategory subcategory;

    // Constructors
    public Product() {}
    
    public Product(String name, String description, double price, String state, Subcategory subcategory) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.state = state;
        this.subcategory = subcategory;
    }
    
    public Product(String name, String description, double price, String state) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.state = state;
    }
    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public Subcategory getSubcategory() { return subcategory; }
    public void setSubcategory(Subcategory subcategory) { this.subcategory = subcategory; }
    
}
