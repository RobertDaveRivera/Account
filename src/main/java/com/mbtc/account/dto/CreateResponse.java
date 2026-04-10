package com.mbtc.account.dto;

public class CreateResponse extends Response{

    private int customerNumber;

    public int getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(int customerNumber) {
        this.customerNumber = customerNumber;
    }
}
