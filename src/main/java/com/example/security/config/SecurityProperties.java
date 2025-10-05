package com.example.security.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "app.security")
public class SecurityProperties {
    private List<String> excludedIps;

    public List<String> getExcludedIps() {
        return excludedIps;
    }

    public void setExcludedIps(List<String> excludedIps) {
        this.excludedIps = excludedIps;
    }
}
