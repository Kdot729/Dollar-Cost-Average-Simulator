package com.example.stockanalytics.polygon_mongo_integration.utils.field;

import static org.junit.jupiter.api.Assertions.assertAll;

import java.time.LocalDate;
import java.util.Date;
import java.util.Map;

import org.junit.jupiter.api.Test;

import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.AddressDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.BrandDocument;
import com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail.TickerDetailDocument;

public class TickerDetailFieldExtractionTest implements FieldExtractionTest
{
    private static final String NAME_FIELD = "name";
    private static final String MARKET_FIELD = "market";
    private static final String LOCALE_FIELD = "locale";
    private static final String PRIMARY_EXCHANGE_FIELD = "primaryExchange";
    private static final String TYPE_FIELD = "type";
    private static final String ACTIVE_FIELD = "active";
    private static final String CURRENCY_NAME_FIELD = "currencyName";
    private static final String CIK_FIELD = "cik";
    private static final String COMPOSITE_FIGI_FIELD = "compositeFigi";
    private static final String SHARE_CLASS_FIGI_FIELD = "shareClassFigi";
    private static final String MARKET_CAP_FIELD = "marketCap";
    private static final String PHONE_NUMBER_FIELD = "phoneNumber";
    private static final String ADDRESS_FIELD = "address";
    private static final String DESCRIPTION_FIELD = "description";
    private static final String SIC_CODE_FIELD = "sicCode";
    private static final String SIC_DESCRIPTION_FIELD = "sicDescription";
    private static final String TICKER_ROOT_FIELD = "tickerRoot";
    private static final String HOMEPAGE_URL_FIELD = "homepageUrl";
    private static final String TOTAL_EMPLOYEES_FIELD = "totalEmployees";
    private static final String LIST_DATE_FIELD = "listDate";
    private static final String BRANDING_FIELD = "branding";
    private static final String SHARE_CLASS_SHARES_OUTSTANDING_FIELD = "shareClassSharesOutstanding";
    private static final String WEIGHTED_SHARES_OUTSTANDING_FIELD = "weightedSharesOutstanding";
    private static final String ROUND_LOT_FIELD = "roundLot";
    private static final int EXPECTED_NUMBER_OF_FIELDS = 25;

    @Test
    public void testExtractFieldsFromDocument() throws IllegalAccessException
    {
        String name = "Coinbase Global, Inc. Class A Common Stock";
        String market = "stocks";
        String locale = "us";
        String primaryExchange = "XNAS";
        String type = "CS";
        boolean active = true;
        String currencyName = "usd";
        String cik = "0001679788";
        String compositeFigi = "BBG00ZGF7771";
        String shareClassFigi = "BBG00ZGF7799";
        double marketCap = 7.1705874584946e+10;
        String phoneNumber = "(302) 636-5401";
        AddressDocument address = new AddressDocument("C/O CORPORATION SERVICE COMPANY", "251 LITTLE FALLS DRIVE", "WILMINGTON", "DE", 19808);
        String description = "Founded in 2012, Coinbase is the leading cryptocurrency exchange platform in the United States. The company intends to be the safe and regulation-compliant point of entry for retail investors and institutions into the cryptocurrency economy. Users can establish an account directly with the firm, instead of using an intermediary, and many choose to allow Coinbase to act as a custodian for their cryptocurrency, giving the company breadth beyond that of a traditional financial exchange. While the company still generates the majority of its revenue from transaction fees charged to its retail customers, Coinbase uses internal investment and acquisitions to expand into adjacent businesses, such as prime brokerage and data analytics.";
        int sicCode = 6199;
        String sicDescription = "FINANCE SERVICES";
        String homepageUrl = "https://www.coinbase.com";
        int totalEmployees = 3416;
        Date listDate = TestFieldProvider.toDate(LocalDate.of(2021, 04, 14));
        BrandDocument branding = new BrandDocument(
            "https://api.polygon.io/v1/reference/company-branding/Y29pbmJhc2UuY29t/images/2024-10-01_logo.svg", 
            "https://api.polygon.io/v1/reference/company-branding/Y29pbmJhc2UuY29t/images/2024-10-01_icon.png"
        );
        long shareClassSharesOutstanding = 204910000L;
        long weightedSharesOutstanding = 250350443L;
        int roundLot = 100;
    
        TickerDetailDocument document = new TickerDetailDocument(
            TestFieldProvider.COIN_TICKER, name, market, locale, primaryExchange, type, active, currencyName, cik, compositeFigi,
            shareClassFigi, marketCap, phoneNumber, address, description, sicCode, sicDescription,
            TestFieldProvider.COIN_TICKER, homepageUrl, totalEmployees, listDate, branding, shareClassSharesOutstanding,
            weightedSharesOutstanding, roundLot
        );
    
        Map<String, Object> fields = TestFieldProvider.extractAndValidateFields(document, EXPECTED_NUMBER_OF_FIELDS);
    
        assertAll(
            () -> TestFieldProvider.assertFieldEquals(TestFieldProvider.TICKER_FIELD, TestFieldProvider.COIN_TICKER, fields),
            () -> TestFieldProvider.assertFieldEquals(NAME_FIELD, name, fields),
            () -> TestFieldProvider.assertFieldEquals(MARKET_FIELD, market, fields),
            () -> TestFieldProvider.assertFieldEquals(LOCALE_FIELD, locale, fields),
            () -> TestFieldProvider.assertFieldEquals(PRIMARY_EXCHANGE_FIELD, primaryExchange, fields),
            () -> TestFieldProvider.assertFieldEquals(TYPE_FIELD, type, fields),
            () -> TestFieldProvider.assertFieldEquals(ACTIVE_FIELD, active, fields),
            () -> TestFieldProvider.assertFieldEquals(CURRENCY_NAME_FIELD, currencyName, fields),
            () -> TestFieldProvider.assertFieldEquals(CIK_FIELD, cik, fields),
            () -> TestFieldProvider.assertFieldEquals(COMPOSITE_FIGI_FIELD, compositeFigi, fields),
            () -> TestFieldProvider.assertFieldEquals(SHARE_CLASS_FIGI_FIELD, shareClassFigi, fields),
            () -> TestFieldProvider.assertFieldEquals(MARKET_CAP_FIELD, marketCap, fields),
            () -> TestFieldProvider.assertFieldEquals(PHONE_NUMBER_FIELD, phoneNumber, fields),
            () -> TestFieldProvider.assertFieldEquals(ADDRESS_FIELD, address, fields),
            () -> TestFieldProvider.assertFieldEquals(DESCRIPTION_FIELD, description, fields),
            () -> TestFieldProvider.assertFieldEquals(SIC_CODE_FIELD, sicCode, fields),
            () -> TestFieldProvider.assertFieldEquals(SIC_DESCRIPTION_FIELD, sicDescription, fields),
            () -> TestFieldProvider.assertFieldEquals(TICKER_ROOT_FIELD, TestFieldProvider.COIN_TICKER, fields),
            () -> TestFieldProvider.assertFieldEquals(HOMEPAGE_URL_FIELD, homepageUrl, fields),
            () -> TestFieldProvider.assertFieldEquals(TOTAL_EMPLOYEES_FIELD, totalEmployees, fields),
            () -> TestFieldProvider.assertFieldEquals(LIST_DATE_FIELD, listDate, fields),
            () -> TestFieldProvider.assertFieldEquals(BRANDING_FIELD, branding, fields),
            () -> TestFieldProvider.assertFieldEquals(SHARE_CLASS_SHARES_OUTSTANDING_FIELD, shareClassSharesOutstanding, fields),
            () -> TestFieldProvider.assertFieldEquals(WEIGHTED_SHARES_OUTSTANDING_FIELD, weightedSharesOutstanding, fields),
            () -> TestFieldProvider.assertFieldEquals(ROUND_LOT_FIELD, roundLot, fields)
        );
    }    

    @Test
    public void testExtractFieldsFromDocumentWithNullValues() throws IllegalAccessException
    {
        TickerDetailDocument nullDocument = new TickerDetailDocument(
            null, null, null, null, null, null, false, null, null, null,
            null, 0.0, null, null, null, 0, null,
            null, null, 0, null, null, 0L, 0L, 0
        );

        Map<String, Object> fields = TestFieldProvider.extractAndValidateFields(nullDocument, EXPECTED_NUMBER_OF_FIELDS);

        assertAll(
            () -> TestFieldProvider.assertFieldNull(TestFieldProvider.TICKER_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(NAME_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(MARKET_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(LOCALE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(PRIMARY_EXCHANGE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(TYPE_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(ACTIVE_FIELD, false, fields),
            () -> TestFieldProvider.assertFieldNull(CURRENCY_NAME_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(CIK_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(COMPOSITE_FIGI_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(SHARE_CLASS_FIGI_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(MARKET_CAP_FIELD, 0.0, fields),
            () -> TestFieldProvider.assertFieldNull(PHONE_NUMBER_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(ADDRESS_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(DESCRIPTION_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(SIC_CODE_FIELD, 0, fields),
            () -> TestFieldProvider.assertFieldNull(SIC_DESCRIPTION_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(TICKER_ROOT_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(HOMEPAGE_URL_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(TOTAL_EMPLOYEES_FIELD, 0, fields),
            () -> TestFieldProvider.assertFieldNull(LIST_DATE_FIELD, fields),
            () -> TestFieldProvider.assertFieldNull(BRANDING_FIELD, fields),
            () -> TestFieldProvider.assertFieldEquals(SHARE_CLASS_SHARES_OUTSTANDING_FIELD, 0L, fields),
            () -> TestFieldProvider.assertFieldEquals(WEIGHTED_SHARES_OUTSTANDING_FIELD, 0L, fields),
            () -> TestFieldProvider.assertFieldEquals(ROUND_LOT_FIELD, 0, fields)
        );
    }
}
