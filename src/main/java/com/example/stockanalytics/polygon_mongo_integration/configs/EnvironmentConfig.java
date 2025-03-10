package com.example.stockanalytics.polygon_mongo_integration.configs;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EnvironmentConfig
{
    @Value("${polygon.api.key}")
    private String apiKey;

    @Value("${polygon.tickers}")
    private List<String> tickers;

    @Value("${cors.allowed.orgins}")
    private List<String> allowedOrigins;

    public String getApiKey()
    {
        return apiKey;
    }

    public void setApiKey(String apiKey)
    {
        this.apiKey = apiKey;
    }

    public List<String> getTickers()
    {
        return tickers;
    }

    public void setTickers(List<String> tickers)
    {
        this.tickers = tickers;
    }

    public List<String> getAllowedOrigins()
    {
        return allowedOrigins;
    }
}