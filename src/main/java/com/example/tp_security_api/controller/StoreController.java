package com.example.tp_security_api.controller;

import com.example.tp_security_api.model.Store;
import com.example.tp_security_api.service.StoreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/stores")
public class StoreController {
    @Autowired
    private StoreService storeService;

    @GetMapping
    public List<Store> getAllStores() {
        return storeService.getAllStores();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Store> getStoreById(@PathVariable int id) {
        Optional<Store> store = storeService.getStoreById(id);
        return store.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public Store createStore(@RequestBody Store store) throws Exception {
        return storeService.saveStore(store);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Store> updateStore(@PathVariable int id, @RequestBody Store storeDetails) throws Exception {
        Optional<Store> storeOptional = storeService.getStoreById(id);
        if (storeOptional.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        Store store = storeOptional.get();
        store.setAdresse(storeDetails.getAdresse());
        store.setLongitude(storeDetails.getLongitude());
        store.setLatitude(storeDetails.getLatitude());
        Store updatedStore = storeService.saveStore(store);
        return ResponseEntity.ok(updatedStore);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStore(@PathVariable int id) {
        storeService.deleteStore(id);
        return ResponseEntity.noContent().build();
    }
}