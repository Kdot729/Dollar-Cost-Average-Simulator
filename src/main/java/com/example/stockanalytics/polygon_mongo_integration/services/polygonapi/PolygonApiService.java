package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PolygonApiService
{
    private final RestTemplate restTemplate;

    public PolygonApiService(RestTemplate restTemplate)
    {
        this.restTemplate = restTemplate;
    }

    public String fetchData(String polygonURL)
    {
        return restTemplate.getForObject(polygonURL, String.class);
    }
}