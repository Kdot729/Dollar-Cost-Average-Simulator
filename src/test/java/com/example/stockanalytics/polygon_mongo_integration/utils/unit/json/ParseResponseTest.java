package com.example.stockanalytics.polygon_mongo_integration.utils.unit.json;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import com.example.stockanalytics.polygon_mongo_integration.utils.JsonUtil;
import com.example.stockanalytics.polygon_mongo_integration.utils.TestFileLoader;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.function.Predicate;
import java.util.function.Supplier;

public class ParseResponseTest
{
    private static final String TICKER_KEY = "ticker";

    @ParameterizedTest
    @MethodSource("com.example.stockanalytics.polygon_mongo_integration.utils.unit.json.TestJsonUtilDataProvider#provideJsonNodeUtilTestCasesForArrayResult")
    public void testParseResponseWithResultArray(Supplier<String> pathSupplier)
    {
        // Arrange & Act & Assert
        parseAndAssertResponse(pathSupplier, JsonNode::isArray, "array");
    }
    
    @ParameterizedTest
    @MethodSource("com.example.stockanalytics.polygon_mongo_integration.utils.unit.json.TestJsonUtilDataProvider#provideJsonNodeUtilTestCasesForObjectResult")
    public void testParseResponseWithResultObject(Supplier<String> pathSupplier)
    {
        // Arrange & Act & Assert
        parseAndAssertResponse(pathSupplier, JsonNode::isObject, "dictionary");
    }

    private void parseAndAssertResponse(Supplier<String> pathSupplier, Predicate<JsonNode> nodeCondition, String expectedType)
    {
        // Arrange & Act
        JsonNode resultNode = getParsedJsonNode(pathSupplier);
        
        // Assert
        assertNotNull(resultNode, "Result should not be null");
        assertTrue(nodeCondition.test(resultNode), "Result should be an " + expectedType);
    }

    @ParameterizedTest
    @MethodSource("com.example.stockanalytics.polygon_mongo_integration.utils.unit.json.TestJsonUtilDataProvider#provideJsonNodeUtilTestCasesForTicker")
    public void validateTickerResponse(Supplier<String> pathSupplier, String expectedTicker)
    {
        // Act & Assert
        JsonNode resultNode = getParsedJsonNode(pathSupplier);
        JsonNode tickerNode = extractTickerNode(resultNode);

        // Assert
        assertNotNull(resultNode, getResultNodeNotNullMessage());
        assertFalse(tickerNode.isMissingNode(), "Ticker node should exist");
        assertEquals(expectedTicker, tickerNode.asText(), "Ticker value should be '" + expectedTicker + "'");
    }

    private JsonNode getParsedJsonNode(Supplier<String> pathSupplier)
    {
        // Arrange
        String responseBody = TestFileLoader.loadTestData(pathSupplier.get());

        // Act
        return JsonUtil.parseResponse(responseBody);
    }

    private JsonNode extractTickerNode(JsonNode resultNode)
    {
        // Act & Assert
        if (resultNode.isArray())
        {
            assertFalse(resultNode.isEmpty(), "Results array should not be empty");
            return resultNode.get(0).path(TICKER_KEY);
        }

        // Act
        return resultNode.path(TICKER_KEY);
    }

    private String getResultNodeNotNullMessage()
    {
        return "Results node should not be null";
    }

    @Test
    public void testParseResponseWithEmtpyResponse()
    {
        // Act
        JsonNode resultNode = JsonUtil.parseResponse("{}");

        // Assert
        assertNull(resultNode, "Null should be returned");
    }

    @Test
    public void testParseResponseWithInvalidJson()
    {
        // Act
        JsonNode resultNode = JsonUtil.parseResponse("{ invalid json }");

        // Assert
        assertNull(resultNode, "Invalid JSON should return null");
    }
}
