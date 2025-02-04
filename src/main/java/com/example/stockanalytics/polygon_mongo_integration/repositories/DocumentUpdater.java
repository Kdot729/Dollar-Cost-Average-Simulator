package com.example.stockanalytics.polygon_mongo_integration.repositories;

import java.util.Map;

import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

import com.example.stockanalytics.polygon_mongo_integration.utils.FieldUtil;

@Repository
public class DocumentUpdater
{
    private final MongoTemplate mongoTemplate;

    public DocumentUpdater(MongoTemplate mongoTemplate)
    {
        this.mongoTemplate = mongoTemplate;
    }

    public boolean updateDocumentIfExists(Object newDocument, String collectionName, String ticker)
    {
        Query query = new Query(TickerCriteria.createTickerCriteria(ticker));
        Class<?> documentClass = newDocument.getClass();
        Object existingDocument = mongoTemplate.findOne(query, documentClass, collectionName);

        if (existingDocument == null)
        {
            return false;
        }

        try
        {
            if (!FieldUtil.isDocumentUpdated(newDocument, existingDocument))
            {
                System.out.println("No fields needed updating in collection " + collectionName);
                return true;
            }

            Map<String, Object> newDocumentMap = FieldUtil.extractFieldsFromDocument(newDocument);
            Update update = new Update();

            newDocumentMap.forEach(update::set);
            mongoTemplate.updateFirst(query, update, collectionName);
            return true;

        }

        catch (IllegalAccessException error)
        {
            throw new RuntimeException("Error accessing fields of the document", error);
        }
    }
}
