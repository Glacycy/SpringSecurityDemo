package fr.digi.demospringsecurity.controller;

import fr.digi.demospringsecurity.entity.UserApp;
import fr.digi.demospringsecurity.repository.UserAppRepository;
import fr.digi.demospringsecurity.service.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("user-app")
public class UserAppController {

    @Autowired
    private UserAppRepository userAppRepository;

    @Autowired
    private CustomUserDetailsService customUserDetailsService;

    @GetMapping()
    public String userApp() throws Exception {
        List<UserApp> users = userAppRepository.findAll();
        return users.toString();
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute UserApp userApp) throws Exception {
        customUserDetailsService.createUser(
                userApp.getEmail(),
                userApp.getPassword()
        );
        return "Utilisateur créé";
    }
}