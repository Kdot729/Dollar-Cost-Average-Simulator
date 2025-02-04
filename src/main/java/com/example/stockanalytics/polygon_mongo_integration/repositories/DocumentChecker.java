package com.example.stockanalytics.polygon_mongo_integration.repositories;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.stereotype.Repository;

import com.example.stockanalytics.polygon_mongo_integration.repositories.query.CompoundKeyQuery;

@Repository
public class DocumentChecker
{
    private final MongoTemplate mongoTemplate;

    public DocumentChecker(
        MongoTemplate mongoTemplate
    )
    {
        this.mongoTemplate = mongoTemplate;
    }

    public <Model> boolean doesDocumentExistByCompoundKey(Model document, String collectionName)
    {
        if (document == null)
        {
            throw new IllegalArgumentException("Document cannot be null");
        }
    
        Query query = CompoundKeyQuery.createCompoundKeyQuery(document);
    
        return mongoTemplate.exists(query, collectionName);
    }
}
