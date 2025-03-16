package com.example.stockanalytics.polygon_mongo_integration.utils;

import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;

public final class DocumentValidator
{
    private DocumentValidator()
    {
        throw new UnsupportedOperationException("DocumentValidator cannot be instantiated");
    }

    public static void validateDocument(Object newDocument)
    {
        if (newDocument == null)
        {
            throw new IllegalArgumentException("Document cannot be null");
        }

        if (!(newDocument instanceof TickerProvider))
        {
            throw new IllegalArgumentException("Document must implement TickerProvider interface");
        }
    }

    public static String checkIfTickerExist(Object newDocument)
    {
        String ticker = ((TickerProvider) newDocument).getTicker();

        if (ticker == null)
        {
            throw new IllegalArgumentException("Document must contain 'ticker' field");
        }

        return ticker;
        
    }
}
