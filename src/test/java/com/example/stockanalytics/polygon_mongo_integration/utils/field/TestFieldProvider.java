package com.example.stockanalytics.polygon_mongo_integration.utils.field;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import java.time.LocalDate;
import java.util.Date;
import java.util.Map;

import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;
import com.example.stockanalytics.polygon_mongo_integration.utils.FieldUtil;

public class TestFieldProvider
{
    public static final String TICKER_FIELD = "ticker";
    public static final String DTE_TICKER = "DTE";
    public static final String COIN_TICKER = "COIN";

    public static Map<String, Object> extractAndValidateFields(Object document, int expectedNumberOfFields) throws IllegalAccessException
    {
        Map<String, Object> fields = FieldUtil.extractFieldsFromDocument(document);

        assertNotNull(fields, "Fields map should not be null");
        assertEquals(expectedNumberOfFields, fields.size(), "Fields map should contain exactly " + expectedNumberOfFields + " keys");

        return fields;
    }

    public static Date toDate(LocalDate localDate)
    {
        return Date.from(localDate.atStartOfDay(DateUtil.UTC_ZONE_ID).toInstant());
    }

    public static String convertCamelCaseToSentence(String camelCaseString)
    {
        StringBuilder result = new StringBuilder();

        for (int index = 0; index < camelCaseString.length(); index++)
        {
            char currentChar = camelCaseString.charAt(index);

            if (Character.isUpperCase(currentChar))
            {
                // Avoid adding a space before the first character
                if (index > 0)
                {
                    result.append(" ");
                }

                result.append(Character.toUpperCase(currentChar));
            }

            else
            {
                result.append(Character.toLowerCase(currentChar));
            }
        }

        return result.toString();
    }

    public static void assertFieldEquals(String field, Object expectedValue, Map<String, Object> fields)
    {
        assertEquals(expectedValue, fields.get(field), convertCamelCaseToSentence(field) + " does not match");
    }

    public static void assertFieldNull(String field, Map<String, Object> fields)
    {
        assertNull(fields.get(field), convertCamelCaseToSentence(field) + " does not equal null");
    }
}
