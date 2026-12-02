package org.example.models.common;

public class Address {
    private String street;       // JSON: street (maxLength: 70)
    private String houseNumber;  // JSON: house_number (maxLength: 10, nullable)
    private String city;         // JSON: city (maxLength: 40)
    private String state;        // JSON: state (maxLength: 40, nullable)
    private String country;      // JSON: country (maxLength: 40)
    private String postalCode;   // JSON: postal_code (maxLength: 10, nullable)

    public Address() {
    }

    public Address(String street, String houseNumber, String city, String state, String country, String postalCode) {
        this.street = street;
        this.houseNumber = houseNumber;
        this.city = city;
        this.state = state;
        this.country = country;
        this.postalCode = postalCode;
    }

    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }

    public String getHouseNumber() { return houseNumber; }
    public void setHouseNumber(String houseNumber) { this.houseNumber = houseNumber; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public String getPostalCode() { return postalCode; }
    public void setPostalCode(String postalCode) { this.postalCode = postalCode; }
}
