package com.example.stockanalytics.polygon_mongo_integration.dto;

import java.time.LocalDate;

import com.example.stockanalytics.polygon_mongo_integration.utils.NumberUtil;
import com.fasterxml.jackson.annotation.JsonIgnore;

public class DcaDTO
{
    @JsonIgnore
    private double closingPrice;
    private LocalDate date;
    private double highPrice;
    private double lowPrice;

    public DcaDTO(double closingPrice, LocalDate date, double highPrice, double lowPrice)
    {
        this.closingPrice = closingPrice;
        this.date = date;
        this.highPrice = highPrice;
        this.lowPrice = lowPrice;
    }

    public double getClosingPrice() { return closingPrice; }
    public LocalDate getDate() { return date; }
    public double getHighPrice() { return highPrice; }
    public double getLowPrice() { return lowPrice; }

    public double getTypicalPrice()
    {
        return NumberUtil.roundToTwoDecimalPlaces((highPrice + lowPrice + closingPrice) / 3.0);
    }

    public double getHighLowCloseAveragePrice()
    {
        return NumberUtil.roundToTwoDecimalPlaces((highPrice + lowPrice + 2 * closingPrice) / 4.0);
    }
}