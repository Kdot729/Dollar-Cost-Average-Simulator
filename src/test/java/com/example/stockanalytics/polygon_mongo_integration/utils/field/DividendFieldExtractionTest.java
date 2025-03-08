package com.example.stockanalytics.polygon_mongo_integration.utils.field;

import static org.junit.jupiter.api.Assertions.assertAll;

import java.time.LocalDate;
import java.util.Date;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.example.stockanalytics.polygon_mongo_integration.documents.DividendDocument;

public class DividendFieldExtractionTest implements FieldExtractionTest
{
    private static final String ID_FIELD = "id";
    private static final String CASH_AMOUNT_FIELD = "cashAmount";
    private static final String CURRENCY_FIELD = "currency";
    private static final String DECLARATION_DATE_FIELD = "declarationDate";
    private static final String DIVIDEND_TYPE_FIELD = "dividendType";
    private static final String EX_DIVIDEND_DATE_FIELD = "exDividendDate";
    private static final String FREQUENCY_FIELD = "frequency";
    private static final String PAY_DATE_FIELD = "payDate";
    private static final String RECORD_DATE_FIELD = "recordDate";
    private static final int EXPECTED_NUMBER_OF_FIELDS = 10;

    @Test
    public void testExtractFieldsFromDocument() throws IllegalAccessException
    {
        String idValue = "Ea0f0a60597625ec7ebc2e5f558cf0edf90c104aef36d05e828377fa6be2e0641";
        double cashAmountValue = 1.09;
        String currencyValue = "USD";
        Date declarationDateValue = TestFieldProvider.toDate(LocalDate.of(2024, 12, 3));
        String dividendTypeValue = "CD";
        Date exDividendDateValue = TestFieldProvider.toDate(LocalDate.of(2024, 12, 16));
        int frequencyValue = 4;
        Date payDateValue = TestFieldProvider.toDate(LocalDate.of(2025, 1, 15));
        Date recordDateValue = TestFieldProvider.toDate(LocalDate.of(2024, 12, 16));

        DividendDocument document = new DividendDocument(
                idValue, cashAmountValue, currencyValue, declarationDateValue, dividendTypeValue,
                exDividendDateValue, frequencyValue, payDateValue, recordDateValue, TestFieldProvider.DTE_TICKER
        );

        Map<String, Object> fields = TestFieldProvider.extractAndValidateFields(document, EXPECTED_NUMBER_OF_FIELDS);

        assertAll(
            () -> TestFieldProvider.assertFieldEquals(ID_FIELD, idValue, fields),
            () -> TestFieldProvider.assertFieldEquals(CASH_AMOUNT_FIELD, cashAmountValue, fields),
            () -> TestFieldProvider.assertFieldEquals(CURRENCY_FIELD, currencyValue, fields),
            () -> TestFieldProvider.assertFieldEquals(DECLARATION_DATE_FIELD, declarationDateValue, fields),
            () -> TestFieldProvider.assertFieldEquals(DIVIDEND_TYPE_FIELD, dividendTypeValue, fields),
            () -> TestFieldProvider.assertFieldEquals(EX_DIVIDEND_DATE_FIELD, exDividendDateValue, fields),
            () -> TestFieldProvider.assertFieldEquals(FREQUENCY_FIELD, frequencyValue, fields),
            () -> TestFieldProvider.assertFieldEquals(PAY_DATE_FIELD, payDateValue, fields),
            () -> TestFieldProvider.assertFieldEquals(RECORD_DATE_FIELD, recordDateValue, fields),
            () -> TestFieldProvider.assertFieldEquals(TestFieldProvider.TICKER_FIELD, TestFieldProvider.DTE_TICKER, fields)
        );
    }

    @Test
    public void testExtractFieldsFromDocumentWithNullValues() throws IllegalAccessException
    {
        DividendDocument nullDocument = new DividendDocument(null, 0, null, null, null, null, 0, null, null, null);
        Map<String, Object> fields = TestFieldProvider.extractAndValidateFields(nullDocument, EXPECTED_NUMBER_OF_FIELDS);

        assertAll(
            () -> TestFieldProvider.assertFieldNull(ID_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(CASH_AMOUNT_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldNull(CURRENCY_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(DECLARATION_DATE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(DIVIDEND_TYPE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(EX_DIVIDEND_DATE_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(FREQUENCY_FIELD, 0, fields),
            () -> TestFieldProvider.assertFieldNull(PAY_DATE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(RECORD_DATE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(TestFieldProvider.TICKER_FIELD, fields)
        );
    }
}
