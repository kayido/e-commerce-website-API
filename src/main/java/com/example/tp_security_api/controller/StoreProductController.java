package com.example.tp_security_api.controller;

import com.example.tp_security_api.model.StoreProduct;
import com.example.tp_security_api.model.StoreProductDTO;
import com.example.tp_security_api.service.StoreProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/store-products")
public class StoreProductController {
    @Autowired
    private StoreProductService storeProductService;

    @GetMapping
    public List<StoreProduct> getAllStoreProducts() {
        return storeProductService.getAllStoreProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StoreProduct> getStoreProductById(@PathVariable int id) {
        Optional<StoreProduct> storeProduct = storeProductService.getStoreProductById(id);
        return storeProduct.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

   @PostMapping
    public StoreProduct createStoreProduct(@RequestBody StoreProductDTO storeProductDTO) {
        return storeProductService.saveStoreProduct(storeProductDTO);
    }

   // Incrémenter la quantité
    @PutMapping("/{id}/increment")
    public ResponseEntity<StoreProduct> incrementQuantity(@PathVariable int id,
                                                          @RequestParam(defaultValue = "1") int amount) {
        StoreProduct updated = storeProductService.incrementQuantity(id, amount);
        return ResponseEntity.ok(updated);
    }

    // Décrémenter la quantité
    @PutMapping("/{id}/decrement")
    public ResponseEntity<StoreProduct> decrementQuantity(@PathVariable int id,
                                                          @RequestParam(defaultValue = "1") int amount) {
        StoreProduct updated = storeProductService.decrementQuantity(id, amount);
        return ResponseEntity.ok(updated);
    }
}