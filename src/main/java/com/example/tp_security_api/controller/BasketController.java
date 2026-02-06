package com.example.tp_security_api.controller;

import com.example.tp_security_api.model.Basket;
import com.example.tp_security_api.service.BasketService;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/baskets")
public class BasketController {

    private final BasketService basketService;

    public BasketController(BasketService basketService) {
        this.basketService = basketService;
    }

    // Ajouter un produit
    @PostMapping("/add")
    public ResponseEntity<Basket> addProduct(@RequestParam Long utilisateurId,
                                             @RequestParam Long productId,
                                             @RequestParam int quantity) {
        Basket basket = basketService.addProductToBasket(utilisateurId, productId, quantity);
        return ResponseEntity.ok(basket);
    }

    // Supprimer un produit
    @DeleteMapping("/remove")
    public ResponseEntity<String> removeProduct(@RequestParam Long utilisateurId,
                                                @RequestParam Long productId) {
        basketService.removeProductFromBasket(utilisateurId, productId);
        return ResponseEntity.ok("Product removed from basket");
    }
    
    @GetMapping("/{utilisateurId}")
    public ResponseEntity<List<Basket>> getBasket(@PathVariable Long utilisateurId) {
        List<Basket> basket = basketService.getBasketByUtilisateur(utilisateurId);
        return ResponseEntity.ok(basket);
    }
    
    @GetMapping("/{utilisateurId}/amount")
    public ResponseEntity<Double> getAmountBasket(@PathVariable Long utilisateurId) {
        List<Basket> basket = basketService.getBasketByUtilisateur(utilisateurId);
        double sum = 0;
        for (Basket b : basket) {
            sum += b.getProduct().getPrice() * b.getQuantity();
        }

        
        return ResponseEntity.ok(sum);
    }
}
