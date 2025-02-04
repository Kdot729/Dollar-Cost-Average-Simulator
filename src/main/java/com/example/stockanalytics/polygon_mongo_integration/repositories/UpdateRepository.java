package com.example.stockanalytics.polygon_mongo_integration.repositories;

import org.springframework.stereotype.Repository;

import com.example.stockanalytics.polygon_mongo_integration.utils.DocumentValidator;

@Repository
public class UpdateRepository
{
    private final InsertRepository insertRepository;
    private final DocumentUpdater documentUpdater;

    public UpdateRepository(
        InsertRepository insertRepository,
        DocumentUpdater documentUpdater
    )
    {
        this.insertRepository = insertRepository;
        this.documentUpdater = documentUpdater;
    }

    public void updateOrInsertDocument(Object newDocument, String collectionName)
    {
        DocumentValidator.validateDocument(newDocument);
        String ticker = DocumentValidator.checkIfTickerExist(newDocument);

        if (documentUpdater.updateDocumentIfExists(newDocument, collectionName, ticker))
        {
            System.out.println("Document processed for update in collection " + collectionName);
        }

        else
        {
            insertRepository.insertDocument(newDocument, collectionName);
        }
    }
}
