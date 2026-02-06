package com.example.tp_security_api.model;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "orders") // ou "customer_order"
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relation avec l'utilisateur
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private Utilisateur utilisateur;

    // Relation avec les produits du panier (copiés dans la commande)
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "order_id")
    private List<OrderItem> items;

    private Date createdAt;
    private OrderStatus status;
    private double amount;
    
    public Order() {}

    public Order(Utilisateur utilisateur, List<OrderItem> items) {
        this.utilisateur = utilisateur;
        this.items = items;
        this.createdAt = new Date();
        this.status = OrderStatus.PAID;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) { this.utilisateur = utilisateur; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public Date getCreatedAt() { return createdAt; }
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    
    public OrderStatus getStatus(){return status;}
    public void setStatus(OrderStatus status){this.status = status;}
    
    public double getAmount(){return amount;}
    public void setAmount(double amount){this.amount = amount;}
}
