package com.cg.models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.math.BigInteger;

@Document(collection = "addresses") // MongoDB collection name
public class Address {

    @Id
    private String id; // MongoDB auto-generated ID
    private String city; // City name
    private String state; // State name
    private BigInteger pincode; // Pincode

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public BigInteger getPincode() {
        return pincode;
    }

    public void setPincode(BigInteger pincode) {
        this.pincode = pincode;
    }
}
