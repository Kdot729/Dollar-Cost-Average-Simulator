package com.example.stockanalytics.polygon_mongo_integration.utils;

public class TestDataFileLoader
{
    private static final String BASE_PATH = "src/test/resources/testdata/";

    public static String getAggregateBarJsonPath()
    {
        return BASE_PATH + "aggregateBar.json";
    }

    public static String getTickerDetailJsonPath()
    {
        return BASE_PATH + "tickerDetail.json";
    }

    public static String getDividendJsonPath()
    {
        return BASE_PATH + "dividend.json";
    }
}

