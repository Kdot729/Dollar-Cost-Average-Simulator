package com.example.stockanalytics.polygon_mongo_integration.services;

import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.dto.DcaDTO;
import com.example.stockanalytics.polygon_mongo_integration.services.polygonapi.integrations.AggregateBarIntegration;
import com.example.stockanalytics.polygon_mongo_integration.utils.DateUtil;

@Service
public class DcaDataRetrievalService
{
    private final DcaQueryService aggregateBarService;
    private final AggregateBarIntegration aggregateBarIntegration;

    public DcaDataRetrievalService(DcaQueryService aggregateBarService, AggregateBarIntegration aggregateBarIntegration)
    {
        this.aggregateBarService = aggregateBarService;
        this.aggregateBarIntegration = aggregateBarIntegration;
    }

    public List<DcaDTO> getOrFetchDcaData(String ticker, String start, String end)
    {
        Date startDate = DateUtil.parseListDate(start);
        Date endDate = DateUtil.parseListDate(end);

        List<DcaDTO> documents = aggregateBarService.findByTickerAndDateRange(ticker, startDate, endDate);

        if (documents.isEmpty())
        {
            aggregateBarIntegration.fetchAndStoreStockData(ticker);
            documents = aggregateBarService.findByTickerAndDateRange(ticker, startDate, endDate);
        }

        return documents;
    }
}
