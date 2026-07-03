package com.example.ioc.model;

public class Order {

    private final Long id;
    private final String customer;
    private final String email;

    public Order(Long id, String customer, String email) {
        this.id = id;
        this.customer = customer;
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public String getEmail() {
        return email;
    }

}
