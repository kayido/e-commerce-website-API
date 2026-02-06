package com.example.tp_security_api.service;

import com.example.tp_security_api.model.Basket;
import com.example.tp_security_api.model.Order;
import com.example.tp_security_api.model.OrderItem;
import com.example.tp_security_api.model.OrderStatus;
import com.example.tp_security_api.model.Utilisateur;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final BasketRepository basketRepository;
    private final OrderRepository orderRepository;
    private final UserRepository utilisateurRepository;

    public OrderService(BasketRepository basketRepository,
                        OrderRepository orderRepository,
                        UserRepository utilisateurRepository) {
        this.basketRepository = basketRepository;
        this.orderRepository = orderRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    @Transactional
    public Order createOrderFromBasket(Long utilisateurId) {
        Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur not found"));

        List<Basket> basketItems = basketRepository.findByUtilisateurId(utilisateurId);
        
        double sum = 0;
        for (Basket b : basketItems) {
            sum += b.getProduct().getPrice() * b.getQuantity();
        }


        if (basketItems.isEmpty()) {
            throw new RuntimeException("Basket is empty");
        }

        List<OrderItem> orderItems = basketItems.stream()
                .map(b -> new OrderItem(b.getProduct(), b.getQuantity()))
                .collect(Collectors.toList());

        Order order = new Order(utilisateur, orderItems);
        order.setAmount(sum);
        Order savedOrder = orderRepository.save(order);

        basketRepository.deleteAll(basketItems);

        return savedOrder;
    }
    public List<Order> getAllOrders(Long utilisateurId){
        return orderRepository.findByUtilisateurId(utilisateurId);
    }
    
    @Transactional
    public Order updateOrderStatus(Long orderId, OrderStatus newStatus) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setStatus(newStatus);
        return orderRepository.save(order);
    }
}
