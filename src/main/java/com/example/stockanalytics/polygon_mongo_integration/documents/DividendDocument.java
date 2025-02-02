package com.example.stockanalytics.polygon_mongo_integration.documents;

import java.util.Date;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import com.fasterxml.jackson.annotation.JsonFormat;

@Document(collection = "dividend")
@CompoundIndexes({
    @CompoundIndex(name = "ticker_ex_dividend_idx", def = "{'ticker': 1, 'exDividendDate': 1}")
})
public class DividendDocument implements TickerProvider
{
    @Id
    private String id;
    private double cashAmount;
    private String currency;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date declarationDate;

    private String dividendType;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date exDividendDate;

    private int frequency;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date payDate;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date recordDate;

    private String ticker;

    public DividendDocument(String id, double cashAmount, String currency, Date declarationDate, String dividendType,
    Date exDividendDate, int frequency, Date payDate, Date recordDate, String ticker)
    {
        this.id = id;
        this.cashAmount = cashAmount;
        this.currency = currency;
        this.declarationDate = declarationDate;
        this.dividendType = dividendType;
        this.exDividendDate = exDividendDate;
        this.frequency = frequency;
        this.payDate = payDate;
        this.recordDate = recordDate;
        this.ticker = ticker;
    }

    public String getTicker()
    {
        return ticker;
    }
}
