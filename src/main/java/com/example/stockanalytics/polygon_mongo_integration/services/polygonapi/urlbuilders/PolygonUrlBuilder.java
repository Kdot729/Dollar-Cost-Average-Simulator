package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders;

public interface PolygonUrlBuilder
{
    public abstract String buildPolygonURL(String ticker, String polygonKey);
}
