package com.example.stockanalytics.polygon_mongo_integration.documents;

public class MockTickerProvider implements TickerProvider
{
    private final String ticker;

    public MockTickerProvider(String ticker)
    {
        this.ticker = ticker;
    }

    @Override
    public String getTicker()
    {
        return ticker;
    }
}
