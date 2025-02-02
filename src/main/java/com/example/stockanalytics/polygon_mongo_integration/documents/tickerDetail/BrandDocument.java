package com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail;

public class BrandDocument
{
    private String logoUrl;
    private String iconUrl;
    
    public BrandDocument(
        String logoUrl,
        String iconUrl
    )
    {
        this.logoUrl = logoUrl;
        this.iconUrl = iconUrl;
    }
}
