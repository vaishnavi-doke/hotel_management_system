package com.model;

public class Customer {

    private int customerId;
    private String name;
    private String contact;
    private String address;
    private String idProof;

    public Customer() {
    }

    public Customer(String name, String contact,
                    String address, String idProof) {

        this.name = name;
        this.contact = contact;
        this.address = address;
        this.idProof = idProof;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public String getContact() {
        return contact;
    }

    public String getAddress() {
        return address;
    }

    public String getIdProof() {
        return idProof;
    }
}

	

