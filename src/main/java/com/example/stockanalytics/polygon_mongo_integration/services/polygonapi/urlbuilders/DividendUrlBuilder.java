package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders;

import org.springframework.web.util.UriComponentsBuilder;

public class DividendUrlBuilder implements PolygonUrlBuilder
{
    @Override
    public String buildPolygonURL(String ticker, String polygonKey)
    {
        return UriComponentsBuilder.fromUriString("https://api.polygon.io/v3/reference/dividends")
            .queryParam("ticker", ticker)
            .queryParam("apiKey", polygonKey)
            .toUriString();
    }
}
