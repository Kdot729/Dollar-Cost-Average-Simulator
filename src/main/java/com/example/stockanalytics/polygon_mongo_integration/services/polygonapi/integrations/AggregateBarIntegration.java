package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.configs.EnvironmentConfig;
import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonApiService;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonResponseProcessor;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders.AggregateBarUrlBuilder;

@Service
public class AggregateBarIntegration extends PolygonIntegration<AggregateBarUrlBuilder, AggregateBarDocument>
{
    public AggregateBarIntegration(
        EnvironmentConfig environmentConfig,
        PolygonApiService polygonApiService,
        AggregateBarUrlBuilder aggregateBarUrlBuilder,
        @Qualifier("aggregateBarResponseProcessor") PolygonResponseProcessor<AggregateBarDocument> polygonResponseProcessor
    )
    {
        super(environmentConfig, polygonApiService, aggregateBarUrlBuilder, polygonResponseProcessor);
    }
}
