
package com.example.welcomeapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Spring Boot Development";
    }

    @GetMapping("/about")
    public String about() {
        return "My name is Arani Yogeswari. I am a B.Tech Artificial Intelligence and Data Science student interested in Java and Spring Boot development.";
    }
}
