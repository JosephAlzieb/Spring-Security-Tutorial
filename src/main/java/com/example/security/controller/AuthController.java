package com.example.security.controller;

import com.example.security.dto.LoginRequest;
import com.example.security.dto.RegisterRequest;
import com.example.security.model.AppUser;
import com.example.security.service.JwtService;
import com.example.security.service.RegistrationService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtService jwtService;
    private final RegistrationService registrationService;

    public AuthController(AuthenticationManager authManager, JwtService jwtService, RegistrationService registrationService) {
        this.authManager = authManager;
        this.jwtService = jwtService;
        this.registrationService = registrationService;
    }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password()));

        UserDetails user = (UserDetails) auth.getPrincipal();
        return jwtService.generateToken(user);
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody RegisterRequest request) {
        try {
            AppUser user = registrationService.register(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Benutzer erfolgreich registriert: " + user.getUsername());
        } catch (IllegalArgumentException e) {
            // Ungültige Eingaben
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (IllegalStateException e) {
            // Benutzer existiert bereits
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        } catch (Exception e) {
            // Sonstige Fehler
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Fehler: " + e.getMessage());
        }
    }
}
