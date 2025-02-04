package com.example.stockanalytics.polygon_mongo_integration.services.database;

import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.repositories.InsertRepository;
import com.example.stockanalytics.polygon_mongo_integration.repositories.UpdateRepository;
import com.example.stockanalytics.polygon_mongo_integration.utils.JsonUtil;
import com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings.JsonToModelMapper;
import com.fasterxml.jackson.databind.JsonNode;

@Service
public class DatabaseInsertion
{
    private final InsertRepository insertRepository;
    private final UpdateRepository updateRepository;

    public DatabaseInsertion(
        InsertRepository insertRepository,
        UpdateRepository updateRepository
    )
    {
        this.insertRepository = insertRepository;
        this.updateRepository = updateRepository;
    }

    public <Model> void insertNodeIntoDatabase(JsonNode node, JsonToModelMapper<Model> mapper, String collectionName) 
    {
        if (JsonUtil.isValidNode(node))
        {
            if (node.isArray())
            {
                for (JsonNode field : node) 
                {
                    Model model = mapper.mapJsonToModel(field);
                    insertRepository.insertDocumentIfNotExists(model, collectionName);
                }

            }

            else if (node.isObject())
            {
                Model model = mapper.mapJsonToModel(node);
                updateRepository.updateOrInsertDocument(model, collectionName);
            } 

            else
            {
                System.out.println("No results found.");
            }
        }
    }
}
