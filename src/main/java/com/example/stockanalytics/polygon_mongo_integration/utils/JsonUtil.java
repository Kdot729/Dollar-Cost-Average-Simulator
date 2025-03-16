package com.example.stockanalytics.polygon_mongo_integration.utils;

import java.io.IOException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;

public final class JsonUtil
{
    private JsonUtil()
    {
        throw new UnsupportedOperationException("JsonUtil cannot be instantiated");
    }

    public static JsonNode parseResponse(String responseBody)
    {
        try
        {
            JsonNode rootNode = JsonUtil.createRootNode(responseBody);
            JsonNode resultNode = rootNode.path("results");

            if (!resultNode.isMissingNode()) 
            {
                JsonNode tickerNode = checkIfTickerExists(rootNode);

                if (tickerNode != null) 
                {
                    appendTickerToResults(resultNode, tickerNode);
                }

                return resultNode;
            }

            else
            {
                return null;
            }
        }

        catch (IOException error)
        {
            return null;
        }
    }

    private static JsonNode checkIfTickerExists(JsonNode rootNode)
    {
        JsonNode tickerNode = rootNode.path("ticker");
        return tickerNode.isMissingNode() ? null : tickerNode;
    }

    private static void appendTickerToResults(JsonNode resultNode, JsonNode tickerNode)
    {
        if (resultNode.isArray()) 
        {
            for (JsonNode result : resultNode) 
            {
                ((ObjectNode) result).set("ticker", tickerNode);
            }
        }
    }    
    
    private static JsonNode createRootNode(String responseBody) throws IOException
    {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.readTree(responseBody);
    }

    public static boolean isValidNode(JsonNode node)
    {
        return node != null && !node.isNull() && node.size() > 0;
    }
}
