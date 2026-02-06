package com.example.tp_security_api.security;

import com.example.tp_security_api.model.Utilisateur;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.tp_security_api.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

   private final JwtUtil jwtUtil;
   private final UserService userService;
   
    public AuthController(JwtUtil jwtUtil, UserService userService) {
        this.jwtUtil = jwtUtil;
        this.userService = userService;
    }
    
   @PostMapping("/login")
    public ResponseEntity<?> loginStandartUser(@RequestParam String email, @RequestParam String password) {
        // Verification simulee des identifiants
        Utilisateur user = userService.authenticate(email, password);
        if (user == null) {
            return ResponseEntity.status(401).body("Email ou mot de passe incorrect.");
        }
        String token = jwtUtil.generateToken(email, "ROLE_USER");
         System.out.println("-----------------------------");
        System.out.println(token);
        return ResponseEntity.ok(token);
    }
    
    @PostMapping("/admin")
    public ResponseEntity<?> login(@RequestParam String username, @RequestParam String password) {
        // Verification simulee des identifiants
   
        if ("admin".equals(username) && "admin123".equals(password)) {
            String token = jwtUtil.generateToken(username, "ROLE_ADMIN");
            return ResponseEntity.ok(token);
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }
}
