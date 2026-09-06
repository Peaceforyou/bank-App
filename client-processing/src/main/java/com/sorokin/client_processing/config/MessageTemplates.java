package com.sorokin.client_processing.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@ConfigurationProperties(prefix = "messages")
@Component
@Data
public class MessageTemplates {

    private Map<String, String> templates = new HashMap<>();

    public String get(String key) {
        return templates.getOrDefault(key, key);
    }
}
