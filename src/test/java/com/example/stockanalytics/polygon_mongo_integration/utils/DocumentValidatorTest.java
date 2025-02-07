package com.example.stockanalytics.polygon_mongo_integration.utils;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import com.example.stockanalytics.polygon_mongo_integration.documents.MockTickerProvider;
import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;

public class DocumentValidatorTest  
{
    private static final String exampleTicker = "MSFT";
    @Test
    void testValidateDocumentWithNullDocument()
    {
        // Act & Assert
        assertIllegalArgumentException(() -> DocumentValidator.validateDocument(null), "Document cannot be null");
    }

    @Test
    void testValidateDocumentWithNonTickerProviderDocument()
    {
        // Arrange
        Object nonTickerProvider = new Object();

        // Act & Assert
        assertIllegalArgumentException(() -> DocumentValidator.validateDocument(nonTickerProvider), "Document must implement TickerProvider interface");
    }

    @Test
    void testValidateDocumentWithValidTickerProviderDocument()
    {
        // Arrange
        TickerProvider validDocument = new MockTickerProvider(exampleTicker);

        // Act & Assert
        assertDoesNotThrow(() -> DocumentValidator.validateDocument(validDocument));
    }

    @Test
    void testCheckIfTickerExistWithNullTicker()
    {
        // Arrange
        TickerProvider documentWithNoTicker = new MockTickerProvider(null);

        // Act & Assert
        assertIllegalArgumentException(() -> DocumentValidator.checkIfTickerExist(documentWithNoTicker), "Document must contain 'ticker' field");
    }

    @Test
    void testCheckIfTickerExistWithValidTicker()
    {
        // Arrange
        TickerProvider validDocument = new MockTickerProvider(exampleTicker);

        // Act
        String ticker = DocumentValidator.checkIfTickerExist(validDocument);

        // Assert
        assertEquals(exampleTicker, ticker);
    }

    private void assertIllegalArgumentException(Executable action, String expectedMessage)
    {
        // Act
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, action);

        // Assert
        assertEquals(expectedMessage, exception.getMessage());
    }
}
