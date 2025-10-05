package com.example.security.service;

import com.example.security.dto.RegisterRequest;
import com.example.security.model.AppUser;
import com.example.security.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class RegistrationService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegistrationService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public AppUser register(RegisterRequest request) {
        // Eingabe validieren
        if (request == null || request.username() == null || request.password() == null) {
            throw new IllegalArgumentException("Username und Passwort müssen angegeben werden");
        }

        // Prüfen, ob Benutzer schon existiert
        if (userRepository.findByUsername(request.username()).isPresent()) {
            throw new IllegalStateException("Benutzer existiert bereits: " + request.username());
        }

        // Neuen Benutzer erstellen
        AppUser user = AppUser.builder()
                .username(request.username())
                .password(passwordEncoder.encode(request.password()))
                .build();

        return userRepository.save(user);
    }
}
