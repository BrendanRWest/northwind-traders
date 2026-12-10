package com.pluralsight.models;

// One row of the Products table, as an object.
// Only the three columns this program reads. The price is money, so it is a BigDecimal.
public class Supplier {
    private int id;
    private String companyName;
    private String contactName;
    private String countryName;

    public Supplier(int id, String companyName, String contactName, String countryName) {
        this.id = id;
        this.companyName = companyName;
        this.contactName = contactName;
        this.countryName = countryName;
    }

    public int getId() {
        return id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getContactName() {
        return contactName;
    }

    public String getCountryName() {
        return countryName;
    }
}