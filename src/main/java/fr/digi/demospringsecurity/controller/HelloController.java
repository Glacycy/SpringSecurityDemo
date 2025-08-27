package fr.digi.demospringsecurity.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/hello-public")
    public String hello() {
        return "Hello";
    }
    @GetMapping("/hello-private")
    public String helloPrivate() {
        return "Hello Private";
    }

    @PostMapping("/hello-public")
    public String helloPublicPost() {
        return "Hello Public Post";
    }
}
