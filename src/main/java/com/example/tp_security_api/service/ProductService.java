
package com.example.tp_security_api.service;

import org.springframework.stereotype.Service;
import java.util.List;
import com.example.tp_security_api.model.Product;
import com.example.tp_security_api.model.ProductDTO;
import com.example.tp_security_api.model.StoreProduct;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {
    
    private final ProductRepository productRepository;
        private final StoreProductRepository storeProductRepository;

    
    public ProductService(ProductRepository productRepository, StoreProductRepository storeProductRepository) {
        this.productRepository = productRepository;
        this.storeProductRepository = storeProductRepository;

    }
    
    /*public List<Product> getAllProducts() {
        return productRepository.findAll();
    }*/
    
    
    public List<ProductDTO> getAllProducts() {
        return productRepository.FindAllProducts().stream()
                .map(ProductDTO::new)
                .collect(Collectors.toList());
    }
    
    
    public ProductDTO getProductById(int id) {
        return productRepository.findById(id).stream()
                .map(ProductDTO::new)
                .collect(Collectors.toList()).get(0);
    }
    
    public Product findProduct(int id) {
        return productRepository.findById(id).orElse(null);
    }
    
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }
    
    public List<StoreProduct> storeProducts(Long productId){
        List<StoreProduct> storeProducts = storeProductRepository.findByProductId(productId);
        
       List<StoreProduct> disponibilities = storeProducts.stream()
        .filter(sp -> sp.getQuantite() >= 1)   // garder uniquement ceux avec quantité >= 1
        .collect(Collectors.toList());         // collecter en liste

        return disponibilities;
        
        
    }
    
    public Product UpdateProduct(Product product) {
        return productRepository.save(product);
    }
    
    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }
}
