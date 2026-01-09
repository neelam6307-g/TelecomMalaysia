package com.practice.Telecom.Malaysia.config;

import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

public class TelecomConfig {

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}

