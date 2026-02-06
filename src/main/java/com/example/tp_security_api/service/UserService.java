
package com.example.tp_security_api.service;
import com.example.tp_security_api.model.Utilisateur;
import org.springframework.stereotype.Service;


@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
   
    public Utilisateur saveUser(Utilisateur u){
        return userRepository.save(u);
    }
    
     public Utilisateur UpdateUser(Utilisateur u){
        return userRepository.save(u);
    }
     
    public Utilisateur updateUser(Long id, Utilisateur u) {
        return userRepository.findById(id).map(existing -> {
            existing.setNom(u.getNom());
            existing.setEmail(u.getEmail());
            existing.setPassword(u.getPassword());
            return userRepository.save(existing);
        }).orElse(null);
    }

    public boolean deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public void deleteAllUsers() {
        userRepository.deleteAll();
    }

    public Utilisateur authenticate(String email, String password) {
        return userRepository.findByEmailAndPassword(email, password).orElse(null);
    }

    public void logout(Long userId) {
        // Ici tu peux invalider un token ou une session
    }
}
