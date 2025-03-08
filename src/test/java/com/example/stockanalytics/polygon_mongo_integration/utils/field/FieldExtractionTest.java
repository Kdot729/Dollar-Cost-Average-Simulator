package com.example.stockanalytics.polygon_mongo_integration.utils.field;

public interface FieldExtractionTest
{
    public abstract void testExtractFieldsFromDocument() throws IllegalAccessException;
    public abstract void testExtractFieldsFromDocumentWithNullValues() throws IllegalAccessException;
}
