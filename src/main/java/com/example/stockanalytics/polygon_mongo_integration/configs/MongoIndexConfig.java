package com.example.stockanalytics.polygon_mongo_integration.configs;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.stereotype.Component;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.DividendDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;

import jakarta.annotation.PostConstruct;

import org.springframework.data.domain.Sort;

@Component
public class MongoIndexConfig
{
    private static final String tickerKey = "ticker";

    private final MongoTemplate mongoTemplate;

    public MongoIndexConfig(
        MongoTemplate mongoTemplate
    )
    {
        this.mongoTemplate = mongoTemplate;
    }

    @PostConstruct
    public void initIndexes()
    {
        createAggregateBarIndex();
        createDividendIndex();
        createTickerDetailIndex();
    }

    private void createAggregateBarIndex()
    {
        mongoTemplate.indexOps(AggregateBarDocument.class).ensureIndex(
            new Index()
                .on(tickerKey, Sort.Direction.ASC)
                .on("date", Sort.Direction.ASC)
                .named("ticker_date_idx")
        );
    }

    private void createDividendIndex()
    {
        mongoTemplate.indexOps(DividendDocument.class).ensureIndex(
            new Index()
                .on(tickerKey, Sort.Direction.ASC)
                .on("exDividendDate", Sort.Direction.ASC)
                .named("ticker_ex_dividend_idx")
        );
    }

    private void createTickerDetailIndex()
    {
        mongoTemplate.indexOps(TickerDetailDocument.class).ensureIndex(
            new Index()
                .on(tickerKey, Sort.Direction.ASC)
                .on("listDate", Sort.Direction.ASC)
                .named("ticker_list_date_idx")
        );
    }
}

