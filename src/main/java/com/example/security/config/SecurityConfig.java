package com.example.security.config;

import com.example.security.filter.JwtAuthorizationFilter;
import com.example.security.filter.LoggingFilter;
import com.example.security.filter.RequestTimingFilter;
import org.springframework.context.annotation.*;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    private final JwtAuthorizationFilter jwtFilter;
    private final LoggingFilter loggingFilter;
    private final RequestTimingFilter timingFilter;

    public SecurityConfig(JwtAuthorizationFilter jwtFilter, LoggingFilter loggingFilter, RequestTimingFilter timingFilter) {
        this.jwtFilter = jwtFilter;
        this.loggingFilter = loggingFilter;
        this.timingFilter = timingFilter;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                // CSRF deaktiviert, da wir stateless JWT verwenden
                .csrf(csrf -> csrf.disable())

                // Stateless Session Management
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // Zugriffskontrolle
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/auth/**").permitAll()
                        .anyRequest().authenticated())

                // Filter-Kette
                .addFilterBefore(loggingFilter, UsernamePasswordAuthenticationFilter.class)
                .addFilterAfter(timingFilter, LoggingFilter.class)
                .addFilterAfter(jwtFilter, RequestTimingFilter.class)
                .build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }
}
