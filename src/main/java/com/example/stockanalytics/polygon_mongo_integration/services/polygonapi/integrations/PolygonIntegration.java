package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations;

import com.example.stockanalytics.polygon_mongo_integration.configs.EnvironmentConfig;
import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonApiService;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonResponseProcessor;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders.PolygonUrlBuilder;

import jakarta.annotation.PostConstruct;

public abstract class PolygonIntegration<UrlBuilder extends PolygonUrlBuilder, DocumentClass extends TickerProvider>
{
    protected final EnvironmentConfig environmentConfig;
    protected final PolygonApiService polygonApiService;
    protected final UrlBuilder urlBuilder;
    protected final PolygonResponseProcessor<DocumentClass> polygonResponseProcessor;

    public PolygonIntegration(
        EnvironmentConfig environmentConfig,
        PolygonApiService polygonApiService,
        UrlBuilder urlBuilder,
        PolygonResponseProcessor<DocumentClass> polygonResponseProcessor
    )
    {
        this.environmentConfig = environmentConfig;
        this.polygonApiService = polygonApiService;
        this.urlBuilder = urlBuilder;
        this.polygonResponseProcessor = polygonResponseProcessor;
    }

    @PostConstruct
    protected void initialize()
    {
        for (String ticker : environmentConfig.getTickers())
        {
            String url = urlBuilder.buildPolygonURL(ticker, environmentConfig.getApiKey());
            String responseBody = polygonApiService.fetchData(url);
            polygonResponseProcessor.saveApiResponseToDatabase(responseBody);
        }
    }
}
