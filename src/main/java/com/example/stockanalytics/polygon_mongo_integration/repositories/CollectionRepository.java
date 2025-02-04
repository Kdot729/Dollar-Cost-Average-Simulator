package com.example.stockanalytics.polygon_mongo_integration.repositories;

import org.springframework.data.mongodb.core.mapping.Document;

public class CollectionRepository
{
    public static <DocumentClass> String getCollectionName(Class<DocumentClass> documentClass)
    {
        Document documentAnnotation = documentClass.getAnnotation(Document.class);
        if (documentAnnotation == null)
        {
            throw new IllegalArgumentException("The provided class is not annotated with @Document");
        }
    
        String collectionName = documentAnnotation.collection();

        if (collectionName.isEmpty())
        {
            throw new IllegalArgumentException("The @Document annotation must specify a collection name.");
        }

        return collectionName;
    }
}
