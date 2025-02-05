package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.configs.EnvironmentConfig;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonApiService;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonResponseProcessor;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders.TickerDetailUrlBuilder;

@Service
public class TickerDetailIntegration extends PolygonIntegration<TickerDetailUrlBuilder, TickerDetailDocument>
{
    public TickerDetailIntegration(
        EnvironmentConfig environmentConfig,
        PolygonApiService polygonApiService,
        @Qualifier("tickerDetailResponseProcessor") PolygonResponseProcessor<TickerDetailDocument> polygonResponseProcessor
    )
    {
        super(environmentConfig, polygonApiService, new TickerDetailUrlBuilder(), polygonResponseProcessor);
    }
}
