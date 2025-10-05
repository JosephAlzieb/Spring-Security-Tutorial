package com.example.security.controller;

import com.example.security.utils.SecurityUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class DemoController {

    private final SecurityUtils currentUser;

    public DemoController(SecurityUtils currentUser) {
        this.currentUser = currentUser;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hallo " + currentUser.getUsername() +
                "! Rollen: " + currentUser.getRoles();
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/admin")
    public String adminOnly() {
        return "Admin-Bereich, User: " + currentUser.getUsername();
    }
}
