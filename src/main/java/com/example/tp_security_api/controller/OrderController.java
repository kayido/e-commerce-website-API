package com.example.tp_security_api.controller;


import com.example.tp_security_api.model.Order;
import com.example.tp_security_api.model.OrderStatus;
import com.example.tp_security_api.service.OrderService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Créer une commande à partir du panier
    @PostMapping("/create/{utilisateurId}")
    public ResponseEntity<Order> createOrder(@PathVariable Long utilisateurId) {
        Order order = orderService.createOrderFromBasket(utilisateurId);
        return ResponseEntity.ok(order);
    }
    @GetMapping("/{utilisateurId}")
    public List<Order> getAllOrders(@PathVariable Long utilisateurId){
        return orderService.getAllOrders(utilisateurId);
    
    }
    
    
     // Mettre à jour le statut d'une commande
    @PutMapping("/{orderId}/status")
    public ResponseEntity<Order> updateStatus(@PathVariable Long orderId,
                                              @RequestParam OrderStatus status) {
        Order updatedOrder = orderService.updateOrderStatus(orderId, status);
        return ResponseEntity.ok(updatedOrder);
    }
    
}
