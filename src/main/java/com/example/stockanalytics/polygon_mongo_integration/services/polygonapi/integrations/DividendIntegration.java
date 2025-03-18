package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.configs.EnvironmentConfig;
import com.example.stockanalytics.polygon_mongo_integration.documents.DividendDocument;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonApiService;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonResponseProcessor;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders.DividendUrlBuilder;

import io.github.resilience4j.ratelimiter.RateLimiterRegistry;

@Service
public class DividendIntegration extends PolygonIntegration<DividendUrlBuilder, DividendDocument>
{
    public DividendIntegration(
        EnvironmentConfig environmentConfig,
        PolygonApiService polygonApiService,
        @Qualifier("dividendResponseProcessor") PolygonResponseProcessor<DividendDocument> polygonResponseProcessor,
        RateLimiterRegistry rateLimiterRegistry
    )
    {
        super(environmentConfig, polygonApiService, new DividendUrlBuilder(), polygonResponseProcessor, rateLimiterRegistry);
    }
}
