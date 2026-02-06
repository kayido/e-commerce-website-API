package com.example.tp_security_api.service;
import API_Externe.OpenStreetMapGeocoder;
import com.example.tp_security_api.model.Store;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StoreService {
    @Autowired
    private StoreRepository storeRepository;

    public List<Store> getAllStores() {
        return storeRepository.findAll();
    }

    public Optional<Store> getStoreById(int id) {
        return storeRepository.findById(id);
    }

    public Store saveStore(Store store) throws Exception {
        
        double [] coordonnates = OpenStreetMapGeocoder.getCoordinates(store.getAdresse());
        
        store.setLatitude(coordonnates[0]);
        store.setLongitude(coordonnates[1]);
        
        return storeRepository.save(store);
    }

    public void deleteStore(int id) {
        storeRepository.deleteById(id);
    }
}