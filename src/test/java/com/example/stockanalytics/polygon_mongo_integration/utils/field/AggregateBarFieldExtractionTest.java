package com.example.stockanalytics.polygon_mongo_integration.utils.field;

import static org.junit.jupiter.api.Assertions.assertAll;

import java.time.Instant;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;

public class AggregateBarFieldExtractionTest implements FieldExtractionTest
{
    private static final String VOLUME_WEIGHT_FIELD = "volumeWeight";
    private static final String CLOSING_PRICE_FIELD = "closingPrice";
    private static final String DATE_FIELD = "date";
    private static final String VOLUMNE_FIELD = "volume";
    private static final String HIGH_PRICE_FIELD = "highPrice";
    private static final String LOW_PRICE_FIELD = "lowPrice";
    private static final String NUMBER_OF_TRADES_FIELD = "numberOfTrades";
    private static final String OPENING_PRICE_FIELD = "openingPrice";
    private static final int EXPECTED_NUMBER_OF_FIELDS = 9;

    @Test
    public void testExtractFieldsFromDocument() throws IllegalAccessException 
    {
        double volumeWeightValue = 291.5196;
        double closingPriceValue = 294.19;
        Instant dateValue = Instant.now();
        long volumeValue = 12080380L;
        double highPriceValue = 303.0999;
        double lowPriceValue = 273.62;
        long numberOfTradesValue = 1737435600000L;
        double openingPriceValue = 298.52;

        AggregateBarDocument document = new AggregateBarDocument(
            volumeWeightValue, closingPriceValue, dateValue, volumeValue, highPriceValue,
            lowPriceValue, numberOfTradesValue, openingPriceValue, TestFieldProvider.DTE_TICKER
        );

        Map<String, Object> fields = TestFieldProvider.extractAndValidateFields(document, EXPECTED_NUMBER_OF_FIELDS);

        assertAll(
            () -> TestFieldProvider.assertFieldEquals(VOLUME_WEIGHT_FIELD, volumeWeightValue, fields),
            () -> TestFieldProvider.assertFieldEquals(CLOSING_PRICE_FIELD, closingPriceValue, fields),
            () -> TestFieldProvider.assertFieldEquals(DATE_FIELD, dateValue, fields),
            () -> TestFieldProvider.assertFieldEquals(VOLUMNE_FIELD, volumeValue, fields),
            () -> TestFieldProvider.assertFieldEquals(HIGH_PRICE_FIELD, highPriceValue, fields),
            () -> TestFieldProvider.assertFieldEquals(LOW_PRICE_FIELD, lowPriceValue, fields),
            () -> TestFieldProvider.assertFieldEquals(NUMBER_OF_TRADES_FIELD, numberOfTradesValue, fields),
            () -> TestFieldProvider.assertFieldEquals(OPENING_PRICE_FIELD, openingPriceValue, fields),
            () -> TestFieldProvider.assertFieldEquals(TestFieldProvider.TICKER_FIELD, TestFieldProvider.DTE_TICKER, fields)
        );
    }

    @Test
    public void testExtractFieldsFromDocumentWithNullValues() throws IllegalAccessException
    {
        AggregateBarDocument nullDocument = new AggregateBarDocument(
            0.0, 0.0, null, 0, 0.0,
            0.0, 0, 0.0, null
        );
        Map<String, Object> fields = TestFieldProvider.extractAndValidateFields(nullDocument, EXPECTED_NUMBER_OF_FIELDS);

        assertAll(
            () -> TestFieldProvider.assertFieldEquals(VOLUME_WEIGHT_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldEquals(CLOSING_PRICE_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldNull(DATE_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(VOLUMNE_FIELD, 0L, fields),
            () -> TestFieldProvider.assertFieldEquals(HIGH_PRICE_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldEquals(LOW_PRICE_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldEquals(NUMBER_OF_TRADES_FIELD, 0L, fields),
            () -> TestFieldProvider.assertFieldEquals(OPENING_PRICE_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldNull(TestFieldProvider.TICKER_FIELD, fields)
        );
    }
}
