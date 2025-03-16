package com.example.stockanalytics.polygon_mongo_integration.services;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.example.stockanalytics.polygon_mongo_integration.dto.DcaDTO;
import com.example.stockanalytics.polygon_mongo_integration.repositories.query.AggregateBarQuery;

@Service
public class DcaQueryService
{
    private final AggregateBarQuery aggregateBarQuery;

    public DcaQueryService(AggregateBarQuery aggregateBarQuery)
    {
        this.aggregateBarQuery = aggregateBarQuery;
    }

    public List<DcaDTO> findByTickerAndDateRange(String ticker, Date startDate, Date endDate)
    {
        return aggregateBarQuery.findByTickerAndDateRange(ticker, startDate, endDate)
            .stream()
            .map(doc -> new DcaDTO(doc.getClosingPrice(), doc.getDate(), doc.getHighPrice(), doc.getLowPrice()))
            .collect(Collectors.toList());
    }
}
