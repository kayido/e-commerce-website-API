package com.example.tp_security_api.controller;

import com.example.tp_security_api.model.Product;
import com.example.tp_security_api.model.ProductDTO;
import com.example.tp_security_api.model.StoreProduct;
import com.example.tp_security_api.model.Subcategory;
import com.example.tp_security_api.service.ProductRepository;
import com.example.tp_security_api.service.ProductService;
import com.example.tp_security_api.service.SubcategoryRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.HtmlUtils;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final SubcategoryRepository subcat;
    private final ProductRepository prorep;

    public ProductController(ProductService productService, SubcategoryRepository subcat, ProductRepository prorep) {
        this.productService = productService;
        this.subcat = subcat;
        this.prorep = prorep;
    }

    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public ProductDTO getProductById(@PathVariable int id) {
        return productService.getProductById(id);
    }

    @GetMapping("/{id}/disponibility")
    public List<String> getDisponibility(@PathVariable long id) {
        List<StoreProduct> storeProducts = productService.storeProducts(id);

        return storeProducts.stream()
                .map(sp -> HtmlUtils.htmlEscape(sp.getStore().getAdresse())) // échappement
                .toList();
    }

    @PostMapping
    public Product createProduct(@Valid @RequestBody ProductDTO request) {
        Subcategory subcategory = subcat.findById(request.getSubcategoryId())
                .orElseThrow(() -> new RuntimeException("Subcategory not found"));

        // Échapper toutes les entrées utilisateur
        String safeName = HtmlUtils.htmlEscape(request.getName());
        String safeDescription = HtmlUtils.htmlEscape(request.getDescription());
        String safeState = HtmlUtils.htmlEscape(request.getState());

        Product product = new Product(
                safeName,
                safeDescription,
                request.getPrice(),
                safeState,
                subcategory
        );

        return productService.saveProduct(product);
    }

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable int id, @Valid @RequestBody ProductDTO request) {
        Product product = prorep.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Échapper les nouvelles valeurs
        product.setName(HtmlUtils.htmlEscape(request.getName()));
        product.setDescription(HtmlUtils.htmlEscape(request.getDescription()));
        product.setPrice(request.getPrice());
        product.setState(HtmlUtils.htmlEscape(request.getState()));

        Subcategory subcategory = subcat.findById(request.getSubcategoryId())
                .orElseThrow(() -> new RuntimeException("Subcategory not found"));
        product.setSubcategory(subcategory);

        return productService.UpdateProduct(product);
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable int id) {
        productService.deleteProduct(id);
    }
}
