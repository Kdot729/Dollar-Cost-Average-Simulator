package com.example.stockanalytics.polygon_mongo_integration.documents.tickerDetail;

public class AddressDocument
{
    private String address1;
    private String address2;
    private String city;
    private String state;
    private int postalCode;

    public AddressDocument(String address1, String address2, String city, String state, int postalCode)
    {
        this.address1 = address1;
        this.address2 = address2;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
    }
}
