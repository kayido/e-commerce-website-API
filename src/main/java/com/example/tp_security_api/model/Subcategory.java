package com.example.tp_security_api.model;
import jakarta.persistence.*;

@Entity
@Table(name = "subcategory")
public class Subcategory {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    private String name;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;

    // Constructors
    public Subcategory() {}
    
    public Subcategory(String name, Category category) {
        this.name = name;
        this.category = category;
    }
    
    @Override
    public String toString(){
        return this.getName();
    }
    // Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
}
