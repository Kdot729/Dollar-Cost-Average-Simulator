package com.example.stockanalytics.polygon_mongo_integration.repositories;

import org.springframework.data.mongodb.core.query.Criteria;

public class TickerCriteria
{
    public static Criteria createTickerCriteria(Object ticker)
    {
        return Criteria.where("ticker").is(ticker);
    }
}
