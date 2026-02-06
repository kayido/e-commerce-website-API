package com.example.tp_security_api.service;

import com.example.tp_security_api.model.Basket;
import com.example.tp_security_api.model.Product;
import com.example.tp_security_api.model.StoreProduct;
import com.example.tp_security_api.model.Utilisateur;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class BasketService {

    private final BasketRepository basketRepository;
    private final ProductRepository productRepository;
    private final UserRepository utilisateurRepository;
    private final StoreProductRepository storeProductRepository;

    public BasketService(BasketRepository basketRepository,
                         ProductRepository productRepository,
                         UserRepository utilisateurRepository,
                         StoreProductRepository storeProductRepository
                         ) {
        this.basketRepository = basketRepository;
        this.productRepository = productRepository;
        this.utilisateurRepository = utilisateurRepository;
        this.storeProductRepository = storeProductRepository;
    }

    // Ajouter un produit avec quantité
    public Basket addProductToBasket(Long utilisateurId, Long productId, int quantity) {
        Utilisateur utilisateur = utilisateurRepository.findById(utilisateurId)
                .orElseThrow(() -> new RuntimeException("Utilisateur not found"));
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Vérifier le stock du produit dans le store
        List<StoreProduct> storeProducts = storeProductRepository.findByProductId(product.getId());

        if (storeProducts.isEmpty()) {
            throw new RuntimeException("Aucun stock trouvé pour le produit " + product.getId());
        }

        boolean hasEnoughStock = storeProducts.stream()
            .anyMatch(sp -> sp.getQuantite() >= quantity);

        if (!hasEnoughStock) {
            throw new InsufficientStockException("Stock insuffisant pour satisfaire la demande. Aucun store n'a assez de quantité.");
        }

        // Créer le panier
        Basket basket = new Basket(utilisateur, product, quantity);
        return basketRepository.save(basket);
    }

    // Supprimer un produit du panier
    @Transactional
    public void removeProductFromBasket(Long utilisateurId, Long productId) {
        basketRepository.deleteByUtilisateurIdAndProductId(utilisateurId, productId);
    }
    // Récuperer tous les produits du panier d un utilisateur
    public List<Basket> getBasketByUtilisateur(Long utilisateurId) {
        return basketRepository.findByUtilisateurId(utilisateurId);
    }
}
