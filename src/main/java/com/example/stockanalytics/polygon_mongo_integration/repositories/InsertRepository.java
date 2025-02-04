package com.example.stockanalytics.polygon_mongo_integration.repositories;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class InsertRepository
{
    private final MongoTemplate mongoTemplate;
    private final DocumentChecker documentChecker;

    public InsertRepository(
        MongoTemplate mongoTemplate,
        DocumentChecker documentChecker
    )
    {
        this.mongoTemplate = mongoTemplate;
        this.documentChecker = documentChecker;
    }

    public <Model> void insertDocumentIfNotExists(Model document, String collectionName)
    {
        if (!documentChecker.doesDocumentExistByCompoundKey(document, collectionName))
        {
            insertDocument(document, collectionName);
        }

        else
        {
            System.out.println("Exact document already exists in collection " + collectionName);
        }
    }

    public <Model> void insertDocument(Model document, String collectionName)
    {
        mongoTemplate.save(document, collectionName);
        System.out.println("Document inserted into collection " + collectionName);
    }
}
