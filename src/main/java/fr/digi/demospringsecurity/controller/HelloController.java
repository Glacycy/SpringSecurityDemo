package fr.digi.demospringsecurity.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }
    @GetMapping("/hello/private")
    public String helloPrivate() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();
        String authorities = authentication.getAuthorities().toString();
        return String.format("Hello - Utilisateur connecté: %s, Rôles, %s", username, authorities);
    }

    @PostMapping("/hello")
    public String helloPublicPost() {
        return "Hello Public Post";
    }
}
