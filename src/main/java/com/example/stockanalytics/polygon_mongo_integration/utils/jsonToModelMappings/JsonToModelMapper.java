package com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings;

import com.fasterxml.jackson.databind.JsonNode;

public interface JsonToModelMapper<Model>
{
    Model mapJsonToModel(JsonNode jsonNode);
}
