package com.example.stockanalytics.polygon_mongo_integration.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class AppConfig
{

    @Bean
    public RestTemplate restTemplate()
    {
        return new RestTemplate();
    }
}
