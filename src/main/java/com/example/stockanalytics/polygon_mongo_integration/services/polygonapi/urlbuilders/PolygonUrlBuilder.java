package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders;

import org.springframework.web.util.UriComponentsBuilder;

public interface PolygonUrlBuilder
{
    public abstract String buildPolygonURL(String ticker, String polygonKey);

    public default String buildNextPolygonURL(String polygonKey, String nextUrl)
    {
        return UriComponentsBuilder.fromUriString(nextUrl)
                                  .queryParam("apiKey", polygonKey)
                                  .toUriString();
    }
}
