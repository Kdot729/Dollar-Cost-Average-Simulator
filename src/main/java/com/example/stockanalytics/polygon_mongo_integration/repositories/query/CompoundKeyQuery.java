package com.example.stockanalytics.polygon_mongo_integration.repositories.query;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;

import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;

import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

public class CompoundKeyQuery
{
    public static <Model> Query createCompoundKeyQuery(Model document)
    {
        Query query = new Query();
        Class<?> documentClass = document.getClass();
        Set<String> compoundKeyFields = getCompoundKeyFields(documentClass);

        for (Field field : documentClass.getDeclaredFields())
        {
            field.setAccessible(true);

            try
            {
                Object value = field.get(document);

                // Only include fields that are part of the compound key
                if (value != null && compoundKeyFields.contains(field.getName()))
                {
                    query.addCriteria(Criteria.where(field.getName()).is(value));
                }

            }

            catch (IllegalAccessException error)
            {
                error.printStackTrace();
            }
        }

        return query;
    }

    private static <Model> Set<String> getCompoundKeyFields(Class<Model> documentClass)
    {
        Set<String> keyFields = new HashSet<>();

        // Check if @CompoundIndexes is present on the class
        if (documentClass.isAnnotationPresent(CompoundIndexes.class))
        {
            CompoundIndexes indexes = documentClass.getAnnotation(CompoundIndexes.class);
            
            for (CompoundIndex index : indexes.value())
            {
                String definition = index.def();

                // Extract field names from the JSON-like definition
                // Remove curly braces and single quotes
                definition = definition.replaceAll("[{}']", "");
                String[] parts = definition.split(",");

                for (String part : parts)
                {
                    // Get the field name before the colon
                    String fieldName = part.trim().split(":")[0].trim();
                    keyFields.add(fieldName);
                }
            }
        }

        return keyFields;
    }
}
