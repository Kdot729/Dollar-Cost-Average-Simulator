package com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings;

import com.example.stockanalytics.polygon_mongo_integration.documents.DividendDocument;
import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;
import com.fasterxml.jackson.databind.JsonNode;

public class DividendJsonToModelMapper implements JsonToModelMapper<DividendDocument>
{
    @Override
    public DividendDocument mapJsonToModel(JsonNode node)
    {
        return new DividendDocument(
            node.path("id").asText(),
            node.path("cash_amount").asDouble(),
            node.path("currency").asText(),
            DateUtil.parseListDate(node.path("declaration_date").asText()),
            node.path("dividend_type").asText(),
            DateUtil.parseListDate(node.path("ex_dividend_date").asText()),
            node.path("frequency").asInt(),
            DateUtil.parseListDate(node.path("pay_date").asText()),
            DateUtil.parseListDate(node.path("record_date").asText()),
            node.path("ticker").asText()
        );
    }
}
