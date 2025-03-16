package com.example.stockanalytics.polygon_mongo_integration.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.stockanalytics.polygon_mongo_integration.dto.DcaDTO;
import com.example.stockanalytics.polygon_mongo_integration.services.DcaDataRetrievalService;

@RestController
@RequestMapping("/dca")
public class DcaController
{
    private final DcaDataRetrievalService dcaDataRetrievalService;

    public DcaController(DcaDataRetrievalService dcaDataRetrievalService)
    {
        this.dcaDataRetrievalService = dcaDataRetrievalService;
    }

    @GetMapping
    public List<DcaDTO> getDcaData(
            @RequestParam(required = true) String start, 
            @RequestParam(required = true) String end,
            @RequestParam(required = true) String ticker,
            @RequestParam(required = true) int frequency
    )
    {
        if (start.isBlank() || end.isBlank() || ticker.isBlank())
        {
            throw new IllegalArgumentException("Start, End dates, and Ticker must be provided and cannot be blank");
        }

        if (frequency <= 0)
        {
            throw new IllegalArgumentException("Frequency must be a positive integer");
        }

        return dcaDataRetrievalService.getOrFetchDcaData(ticker, start, end);
    }
}
