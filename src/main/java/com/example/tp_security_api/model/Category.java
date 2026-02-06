
package com.example.tp_security_api.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Category {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    // Constructor, getters, and setters
    public Category(int id, String name) {
        this.id = id;
        this.name = name;
    }
    public Category(){}
    
    public String getName(){
        return name;
    }
}