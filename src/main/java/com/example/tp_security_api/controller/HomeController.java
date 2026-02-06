
package com.example.tp_security_api.controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.tp_security_api.model.Utilisateur;
import org.apache.commons.text.StringEscapeUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.tp_security_api.service.UserRepository;
import com.example.tp_security_api.model.Utilisateur;
import java.util.List;


@RestController
public class HomeController {

    @GetMapping("/")
    public String Hello() {
        return "Welcome in E-commerce Website API";
    }
}
