package com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail;

import java.util.Date;

import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.mapping.Document;

import com.example.stockanalytics.polygon_mongo_integration.documents.TickerProvider;
import com.fasterxml.jackson.annotation.JsonFormat;

@Document(collection = "ticker_detail")
@CompoundIndexes({
    @CompoundIndex(name = "ticker_list_date_idx", def = "{'ticker': 1, 'listDate': 1}")
})
public class TickerDetailDocument implements TickerProvider
{
    private String ticker;
    private String name;
    private String market;
    private String locale;
    private String primaryExchange;
    private String type;
    private boolean active;
    private String currencyName;
    private String cik;
    private String compositeFigi;
    private String shareClassFigi;
    private double marketCap;
    private String phoneNumber;
    private AddressDocument address;
    private String description;
    private int sicCode;
    private String sicDescription;
    private String tickerRoot;
    private String homepageUrl;
    private int totalEmployees;

    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date listDate;

    private BrandDocument branding;
    private long shareClassSharesOutstanding;
    private long weightedSharesOutstanding;
    private int roundLot;

    public TickerDetailDocument(String ticker, String name, String market, String locale, String primaryExchange,
    String type, boolean active, String currencyName, String cik, String compositeFigi,
    String shareClassFigi, double marketCap, String phoneNumber, AddressDocument address,
    String description, int sicCode, String sicDescription, String tickerRoot, String homepageUrl,
    int totalEmployees, Date listDate, BrandDocument branding, long shareClassSharesOutstanding,
    long weightedSharesOutstanding, int roundLot)
    {
        this.ticker = ticker;
        this.name = name;
        this.market = market;
        this.locale = locale;
        this.primaryExchange = primaryExchange;
        this.type = type;
        this.active = active;
        this.currencyName = currencyName;
        this.cik = cik;
        this.compositeFigi = compositeFigi;
        this.shareClassFigi = shareClassFigi;
        this.marketCap = marketCap;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.description = description;
        this.sicCode = sicCode;
        this.sicDescription = sicDescription;
        this.tickerRoot = tickerRoot;
        this.homepageUrl = homepageUrl;
        this.totalEmployees = totalEmployees;
        this.listDate = listDate;
        this.branding = branding;
        this.shareClassSharesOutstanding = shareClassSharesOutstanding;
        this.weightedSharesOutstanding = weightedSharesOutstanding;
        this.roundLot = roundLot;
    }

    public String getTicker()
    {
        return ticker;
    }
}
