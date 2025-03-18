package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations;

import com.example.stockanalytics.polygon_mongo_integration.configs.EnvironmentConfig;
import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonApiService;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonResponseProcessor;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders.PolygonUrlBuilder;
import com.example.stockanalytics.polygon_mongo_integration.utils.JsonUtil;

import io.github.resilience4j.ratelimiter.RateLimiter;
import io.github.resilience4j.ratelimiter.RateLimiterRegistry;


public abstract class PolygonIntegration<UrlBuilder extends PolygonUrlBuilder, DocumentClass extends TickerProvider>
{
    protected final EnvironmentConfig environmentConfig;
    protected final PolygonApiService polygonApiService;
    protected final UrlBuilder urlBuilder;
    protected final PolygonResponseProcessor<DocumentClass> polygonResponseProcessor;
    protected final RateLimiter rateLimiter;

    public PolygonIntegration(
        EnvironmentConfig environmentConfig,
        PolygonApiService polygonApiService,
        UrlBuilder urlBuilder,
        PolygonResponseProcessor<DocumentClass> polygonResponseProcessor,
        RateLimiterRegistry rateLimiterRegistry
    )
    {
        this.environmentConfig = environmentConfig;
        this.polygonApiService = polygonApiService;
        this.urlBuilder = urlBuilder;
        this.polygonResponseProcessor = polygonResponseProcessor;
        this.rateLimiter = rateLimiterRegistry.rateLimiter("polygonApiLimiter");
    }

    public void fetchAndStoreStockData(String ticker)
    {
        String url = urlBuilder.buildPolygonURL(ticker, environmentConfig.getApiKey());

        while (url != null)
        {
            String responseBody = fetchDataWithRateLimit(url);
            polygonResponseProcessor.saveApiResponseToDatabase(responseBody);
            url = JsonUtil.extractNextUrl(responseBody);

            if (url != null)
            {
                url = urlBuilder.buildNextPolygonURL(environmentConfig.getApiKey(), url);
            }
        }
    }

    private String fetchDataWithRateLimit(String url)
    {
        boolean permissionGranted = rateLimiter.acquirePermission(1);

        if (!permissionGranted)
        {
            System.out.println("Rate limit reached, waiting...");
        }

        return rateLimiter.executeSupplier(() -> polygonApiService.fetchData(url));
    }
}
