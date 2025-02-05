package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi;

import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.repositories.CollectionRepository;
import com.example.stockanalytics.polygon_mongo_integration.services.database.DatabaseInsertion;
import com.example.stockanalytics.polygon_mongo_integration.utils.JsonUtil;
import com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings.JsonToModelMapper;
import com.fasterxml.jackson.databind.JsonNode;

public class PolygonResponseProcessor<DocumentClass extends TickerProvider>
{
    protected final DatabaseInsertion databaseInsertionService;
    protected final JsonToModelMapper<DocumentClass> jsonToModelMapper;
    protected final Class<DocumentClass> documentClass;

    public PolygonResponseProcessor(
        DatabaseInsertion databaseInsertionService,
        JsonToModelMapper<DocumentClass> jsonToModelMapper,
        Class<DocumentClass> documentClass
    )
    {
        this.databaseInsertionService = databaseInsertionService;
        this.jsonToModelMapper = jsonToModelMapper;
        this.documentClass = documentClass;
    }

    public void saveApiResponseToDatabase(String responseBody)
    {
        JsonNode node = JsonUtil.parseResponse(responseBody);
        String collectionName = CollectionRepository.getCollectionName(documentClass);
        databaseInsertionService.insertNodeIntoDatabase(node, jsonToModelMapper, collectionName);
    }
}
