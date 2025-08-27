package fr.digi.demospringsecurity.controller;

import fr.digi.demospringsecurity.entity.UserApp;
import fr.digi.demospringsecurity.repository.UserAppRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("user-app")
public class UserAppController {

    @Autowired
    private UserAppRepository userAppRepository;

    @GetMapping()
    public String userApp() throws Exception {
        List<UserApp> users = userAppRepository.findAll();
        return users.toString();
    }
}