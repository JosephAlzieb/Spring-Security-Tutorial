package com.example.security.filter;

import com.example.security.config.SecurityProperties;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class IpExclusionFilter extends OncePerRequestFilter {

    private final SecurityProperties securityProperties;

    public IpExclusionFilter(SecurityProperties securityProperties) {
        this.securityProperties = securityProperties;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String clientIp = request.getRemoteAddr();

        if(securityProperties.getExcludedIps().contains(clientIp)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN, "Zugriff von dieser IP-Adresse nicht erlaubt");
            return; // Request wird gestoppt
        }

        filterChain.doFilter(request, response); // Weitergabe
    }
}
