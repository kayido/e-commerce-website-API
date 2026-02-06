package com.example.tp_security_api.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.tp_security_api.model.Utilisateur;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.tp_security_api.model.Utilisateur;
import com.example.tp_security_api.service.UserRepository;
import com.example.tp_security_api.service.UserService;


@RestController
@RequestMapping("/utilisateurs")
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class UtilisateurController {
    
    private final UserService userService;

    public UtilisateurController(UserService userService) {
        this.userService = userService;
    }

    
    @GetMapping("/user")
    public ResponseEntity<String> userAccess() {
        return ResponseEntity.ok("Bienvenue utilisateur !");
    }

    @GetMapping("/admin")
    public ResponseEntity<String> adminAccess() {
        return ResponseEntity.ok("Bienvenue administrateur !");
    }
    
    
    @PostMapping("/create")
    public ResponseEntity<?> createUtilisateur(@RequestBody Utilisateur u) {
        System.out.println("------------------------");

        // Validation manuelle
        if (u.getNom() == null || u.getNom().isBlank() ||
            u.getEmail() == null || u.getEmail().isBlank() ||
            u.getPassword() == null || u.getPassword().isBlank()) {
            return ResponseEntity.badRequest().body("Champs obligatoires manquants.");
        }
        
        u.setNom(StringEscapeUtils.escapeHtml4(u.getNom()));
        u.setEmail(StringEscapeUtils.escapeHtml4(u.getEmail()));
        u.setPassword(StringEscapeUtils.escapeHtml4(u.getPassword()));

        // Sauvegarde via service
        Utilisateur savedUser = userService.saveUser(u);

        return ResponseEntity.ok(savedUser);
    }
    
    
    // UPDATE
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @RequestBody Utilisateur u) {
        Utilisateur updated = userService.updateUser(id, u);
        
        u.setNom(StringEscapeUtils.escapeHtml4(u.getNom()));
        u.setEmail(StringEscapeUtils.escapeHtml4(u.getEmail()));
        u.setPassword(StringEscapeUtils.escapeHtml4(u.getPassword()));

        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    //DELETE
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Long id) {
        boolean deleted = userService.deleteUser(id);
        if (!deleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Utilisateur supprimé avec succès.");
    }

    //drop
    @DeleteMapping("/drop")
    public ResponseEntity<?> dropUsers() {
        userService.deleteAllUsers();
        return ResponseEntity.ok("Tous les utilisateurs ont été supprimés.");
    }

    // LOGIN
    /*@PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        Utilisateur user = userService.authenticate(loginRequest.getEmail(), loginRequest.getPassword());
        if (user == null) {
            return ResponseEntity.status(401).body("Email ou mot de passe incorrect.");
        }
        // Ici tu peux générer un JWT ou une session
        return ResponseEntity.ok("Connexion réussie.");
    }

    //LOGOUT
    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestBody LogoutRequest logoutRequest) {
        userService.logout(logoutRequest.getUserId());
        return ResponseEntity.ok("Déconnexion réussie.");
    */
}

