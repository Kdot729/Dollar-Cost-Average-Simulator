package com.example.stockanalytics.polygon_mongo_integration.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.DividendDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;
import com.example.stockanalytics.polygon_mongo_integration.services.database.DatabaseInsertion;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.PolygonResponseProcessor;
import com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings.AggregateBarJsonToModelMapper;
import com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings.DividendJsonToModelMapper;
import com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings.JsonToModelMapper;
import com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings.TickerDetailJsonToModelMapper;

@Configuration
public class PolygonProcessorConfig 
{
    private <DocumentClass extends TickerProvider> PolygonResponseProcessor<DocumentClass> createResponseProcessor(
        DatabaseInsertion databaseInsertionService,
        JsonToModelMapper<DocumentClass> jsonToModelMapper,
        Class<DocumentClass> documentClass
    )
    {
        return new PolygonResponseProcessor<DocumentClass>(databaseInsertionService, jsonToModelMapper, documentClass);
    }

    @Bean(name = "aggregateBarResponseProcessor")
    public PolygonResponseProcessor<AggregateBarDocument> aggregateBarResponseProcessor(
        DatabaseInsertion databaseInsertionService
    )
    {
        return createResponseProcessor(databaseInsertionService, new AggregateBarJsonToModelMapper(), AggregateBarDocument.class);
    }

    @Bean(name = "tickerDetailResponseProcessor")
    public PolygonResponseProcessor<TickerDetailDocument> tickerDetailResponseProcessor(
        DatabaseInsertion databaseInsertionService
    )
    {
        return createResponseProcessor(databaseInsertionService, new TickerDetailJsonToModelMapper(), TickerDetailDocument.class);
    }

    @Bean(name = "dividendResponseProcessor")
    public PolygonResponseProcessor<DividendDocument> dividendResponseProcessor(
        DatabaseInsertion databaseInsertionService
    )
    {
        return createResponseProcessor(databaseInsertionService, new DividendJsonToModelMapper(), DividendDocument.class);
    }
}
