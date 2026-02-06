package com.example.tp_security_api.service;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.apache.commons.text.StringEscapeUtils;
import com.example.tp_security_api.model.Utilisateur;
import java.util.Optional;

/**
 *
 * @author kaido
 */
public interface UserRepository  extends JpaRepository <Utilisateur, Long>{
    // Recherche par email
    Optional<Utilisateur> findByEmail(String email);

    // Recherche par email et mot de passe (?? en pratique, on ne stocke pas le mot de passe en clair)
    Optional<Utilisateur> findByEmailAndPassword(String email, String password);

    // Vérifier si un email existe déjà
    boolean existsByEmail(String email);
}
