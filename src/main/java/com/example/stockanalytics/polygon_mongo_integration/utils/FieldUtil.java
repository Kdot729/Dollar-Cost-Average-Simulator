package com.example.stockanalytics.polygon_mongo_integration.utils;

import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public final class FieldUtil
{
    private FieldUtil()
    {
        throw new UnsupportedOperationException("FieldUtil cannot be instantiated");
    }

    public static Map<String, Object> extractFieldsFromDocument(Object document) throws IllegalAccessException
    {
        Map<String, Object> fieldMap = new HashMap<>();
        for (Field field : getClassDeclaredFields(document))
        {
            field.setAccessible(true);
            fieldMap.put(field.getName(), field.get(document));
        }
        return fieldMap;
    }

    public static boolean isDocumentUpdated(Object newDocument, Object existingDocument) throws IllegalAccessException
    {
        for (Field field : getClassDeclaredFields(newDocument))
        {
            field.setAccessible(true);
            Object newValue = field.get(newDocument);
            Object existingValue = field.get(existingDocument);

            if (!field.getName().equals("_id") && (existingValue == null || !existingValue.equals(newValue)))
            {
                return true;
            }
        }

        return false;
    }

    private static Field[] getClassDeclaredFields(Object document)
    {
        return document.getClass().getDeclaredFields();
    }
}
