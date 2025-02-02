package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders;

import org.springframework.web.util.UriComponentsBuilder;

public class TickerDetailUrlBuilder implements PolygonUrlBuilder
{
    @Override
    public String buildPolygonURL(String ticker, String polygonKey)
    {
        return UriComponentsBuilder.fromUriString("https://api.polygon.io/v3/reference/tickers/{ticker}")
                .queryParam("apiKey", polygonKey)
                .buildAndExpand(ticker)
                .toUriString();
    }

}
