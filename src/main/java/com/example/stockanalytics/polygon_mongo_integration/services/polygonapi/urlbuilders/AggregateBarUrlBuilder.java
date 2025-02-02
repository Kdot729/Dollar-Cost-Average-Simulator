package com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.urlbuilders;

import org.springframework.stereotype.Service;
import org.springframework.web.util.UriComponentsBuilder;

import com.example.stockanalytics.polygon_mongo_integration.repositories.query.LatestDateQuery;
import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;

@Service
public class AggregateBarUrlBuilder implements PolygonUrlBuilder
{
    private LatestDateQuery latestDateDTO;

    public AggregateBarUrlBuilder(LatestDateQuery latestDateDTO)
    {
        this.latestDateDTO = latestDateDTO;
    }

    @Override
    public String buildPolygonURL(String ticker, String polygonKey)
    {
        String latestStockDate = DateUtil.formatDateWithTimezoneToDate(latestDateDTO.getLatestIsoDate(ticker));

        return UriComponentsBuilder.fromUriString("https://api.polygon.io/v2/aggs/ticker/{ticker}")
                .path("/range/1/day/{latestStockDate}/{currentDate}")
                .queryParam("adjusted", "true")
                .queryParam("sort", "asc")
                .queryParam("apiKey", polygonKey)
                .buildAndExpand(ticker, 
                    latestStockDate, DateUtil.getCurrentDate())
                .toUriString();
    }
}
