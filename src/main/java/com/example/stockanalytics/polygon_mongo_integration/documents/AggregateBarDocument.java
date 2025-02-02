package com.example.stockanalytics.polygon_mongo_integration.documents;

import java.time.Instant;

import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "aggregate_bar")
@CompoundIndexes({
    @CompoundIndex(name = "ticker_timestamp_idx", def = "{'ticker': 1, 'date': 1}")
})
public class AggregateBarDocument implements TickerProvider
{
    private double volumeWeight;
    private double closingPrice;
    private Instant date;
    private long volume;
    private double highPrice;
    private double lowPrice;
    private long numberOfTrades;
    private double openingPrice;
    private String ticker;

    public AggregateBarDocument(double volumeWeight, double closingPrice, Instant date, long volume, double highPrice, double lowPrice, long numberOfTrades, double openingPrice, String ticker)
    {
        this.volumeWeight = volumeWeight;
        this.closingPrice = closingPrice;
        this.date = date;
        this.volume = volume;
        this.highPrice = highPrice;
        this.lowPrice = lowPrice;
        this.numberOfTrades = numberOfTrades;
        this.openingPrice = openingPrice;
        this.ticker = ticker;
    }

    public String getTicker()
    {
        return ticker;
    }
}
