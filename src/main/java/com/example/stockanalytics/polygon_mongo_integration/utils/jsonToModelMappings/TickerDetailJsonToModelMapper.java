package com.example.stockanalytics.polygon_mongo_integration.utils.jsonToModelMappings;

import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.AddressDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.BrandDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;
import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;
import com.fasterxml.jackson.databind.JsonNode;

public class TickerDetailJsonToModelMapper implements JsonToModelMapper<TickerDetailDocument>
{
    @Override
    public TickerDetailDocument mapJsonToModel(JsonNode node)
    {
        AddressDocument address = new AddressDocument(
            node.path("address").path("address1").asText(),
            node.path("address").path("address2").asText(),
            node.path("address").path("city").asText(),
            node.path("address").path("state").asText(),
            node.path("address").path("postal_code").asInt()
        );

        BrandDocument branding = new BrandDocument(
            node.path("branding").path("logo_url").asText(),
            node.path("branding").path("icon_url").asText()
        );

        return new TickerDetailDocument(
            node.path("ticker").asText(),
            node.path("name").asText(),
            node.path("market").asText(),
            node.path("locale").asText(),
            node.path("primary_exchange").asText(),
            node.path("type").asText(),
            node.path("active").asBoolean(),
            node.path("currency_name").asText(),
            node.path("cik").asText(),
            node.path("composite_figi").asText(),
            node.path("share_class_figi").asText(),
            node.path("market_cap").asDouble(),
            node.path("phone_number").asText(),
            address,
            node.path("description").asText(),
            node.path("sic_code").asInt(),
            node.path("sic_description").asText(),
            node.path("ticker_root").asText(),
            node.path("homepage_url").asText(),
            node.path("total_employees").asInt(),
            
            DateUtil.parseListDate(node.path("list_date").asText()),
            branding,
            node.path("share_class_shares_outstanding").asLong(),
            node.path("weighted_shares_outstanding").asLong(),
            node.path("round_lot").asInt()
        );
    }
}