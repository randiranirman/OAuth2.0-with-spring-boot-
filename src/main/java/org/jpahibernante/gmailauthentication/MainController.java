package org.jpahibernante.gmailauthentication;


import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@EnableWebSecurity

public class MainController {

    @RequestMapping("/")

    public String home() {
        return "Welcome to the JPA Hibernate Gmail Authentication Example!";
    }

    @RequestMapping("/user")
    public Principal user(Principal user) {
        return user;

    }
}
