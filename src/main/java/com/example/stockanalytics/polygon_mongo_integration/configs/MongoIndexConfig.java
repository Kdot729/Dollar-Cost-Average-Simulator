package com.example.stockanalytics.polygon_mongo_integration.configs;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.index.Index;
import org.springframework.stereotype.Component;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.DividendDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;
import com.example.stockanalytics.polygon_mongo_integration.utils.IndexDefinition;

import jakarta.annotation.PostConstruct;

import java.util.List;

import org.springframework.data.domain.Sort;

@Component
public class MongoIndexConfig
{
    private static final String TICKER_KEY = "ticker";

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
        createIndex(AggregateBarDocument.class, 
                    List.of(
                        new IndexDefinition(TICKER_KEY, Sort.Direction.ASC),
                        new IndexDefinition("date", Sort.Direction.ASC)
                    ), 
                    "ticker_date_idx");
        
        createIndex(DividendDocument.class, 
                    List.of(
                        new IndexDefinition(TICKER_KEY, Sort.Direction.ASC),
                        new IndexDefinition("exDividendDate", Sort.Direction.ASC)
                    ), 
                    "ticker_ex_dividend_idx");
        
        createIndex(TickerDetailDocument.class, 
                    List.of(
                        new IndexDefinition(TICKER_KEY, Sort.Direction.ASC),
                        new IndexDefinition("listDate", Sort.Direction.ASC)
                    ), 
                    "ticker_list_date_idx");
    }

    private void createIndex(Class<? extends TickerProvider> documentClass, List<IndexDefinition> fields, String indexName)
    {
        Index index = new Index();
        fields.forEach(field -> index.on(field.getField(), field.getDirection()));
        index.named(indexName);
        mongoTemplate.indexOps(documentClass).ensureIndex(index);
    }
}
