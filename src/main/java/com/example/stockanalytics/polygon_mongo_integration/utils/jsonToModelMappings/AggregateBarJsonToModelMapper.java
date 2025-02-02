package com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings;

import java.time.Instant;

import com.example.stockanalytics.polygon_mongo_integration.documents.AggregateBarDocument;
import com.fasterxml.jackson.databind.JsonNode;

public class AggregateBarJsonToModelMapper implements JsonToModelMapper<AggregateBarDocument>
{
    @Override
    public AggregateBarDocument mapJsonToModel(JsonNode node)
    {
        return new AggregateBarDocument(
            node.path("vw").asDouble(),
            node.path("c").asDouble(),
            Instant.ofEpochMilli(node.path("t").asLong()),
            node.path("v").asLong(),
            node.path("h").asDouble(),
            node.path("l").asDouble(),
            node.path("n").asLong(),
            node.path("o").asDouble(),
            node.path("ticker").asText()
        );
    }
}
