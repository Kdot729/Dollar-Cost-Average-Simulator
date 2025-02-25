package com.example.stockanalytics.polygon_mongo_integration.utils.unit.json;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.example.stockanalytics.polygon_mongo_integration.utils.JsonUtil;
import com.example.stockanalytics.polygon_mongo_integration.utils.TestFileLoader;
import com.fasterxml.jackson.databind.JsonNode;

import java.io.IOException;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class ParseResponseTest
{
    @ParameterizedTest
    @MethodSource("com.example.stockanalytics.polygon_mongo_integration.utils.unit.json.JsonUtilTestDataProvider#provideJsonNodeUtilTestCasesForArrayResult")
    void testParseResponseWithResultArray(Supplier<String> pathSupplier) throws IOException
    {
        // Arrange & Act & Assert
        parseAndAssertResponse(pathSupplier, JsonNode::isArray, "array");
    }
    
    @ParameterizedTest
    @MethodSource("com.example.stockanalytics.polygon_mongo_integration.utils.unit.json.JsonUtilTestDataProvider#provideJsonNodeUtilTestCasesForObjectResult")
    void testParseResponseWithResultObject(Supplier<String> pathSupplier) throws IOException
    {
        // Arrange & Act & Assert
        parseAndAssertResponse(pathSupplier, JsonNode::isObject, "dictionary");
    }

    private void parseAndAssertResponse(Supplier<String> pathSupplier, Predicate<JsonNode> nodeCondition, String expectedType) throws IOException
    {
        // Arrange
        String responseBody = TestFileLoader.loadTestData(pathSupplier.get());
        
        // Act
        JsonNode resultNode = JsonUtil.parseResponse(responseBody);
        
        // Assert
        assertNotNull(resultNode, "Result should not be null");
        assertTrue(nodeCondition.test(resultNode), "Result should be an " + expectedType);
    }

    @Test
    public void testParseResponseWithEmtpyResponse() throws IOException
    {
        // Act
        JsonNode resultNode = JsonUtil.parseResponse("{}");

        // Assert
        assertNull(resultNode, "Null should be returned");
    }

    @Test
    public void testParseResponseWithInvalidJson() throws IOException
    {
        // Act
        JsonNode resultNode = JsonUtil.parseResponse("{ invalid json }");

        // Assert
        assertNull(resultNode, "Invalid JSON should return null");
    }
}
