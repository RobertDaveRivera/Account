package com.mbtc.account.dto;

import com.mbtc.account.entity.AccountType;
import jakarta.validation.constraints.NotBlank;

public class CreateRequest {
    @NotBlank(message = "customerName is Required")
    private String customerName;
    @NotBlank(message = "customerMobile is required")
    private String customerMobile;
    @NotBlank(message = "customerEmail is required")
    private String customerEmail;
    @NotBlank(message = "address1 is required")
    private String address1;
    private String address2;
    @NotBlank(message = "accountType is required")
    private AccountType accountType;

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerMobile() {
        return customerMobile;
    }

    public void setCustomerMobile(String customerMobile) {
        this.customerMobile = customerMobile;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }

    public void setCustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public String getAddress1() {
        return address1;
    }

    public void setAddress1(String address1) {
        this.address1 = address1;
    }

    public String getAddress2() {
        return address2;
    }

    public void setAddress2(String address2) {
        this.address2 = address2;
    }

    public AccountType getAccountType() {
        return accountType;
    }

    public void setAccountType(AccountType accountType) {
        this.accountType = accountType;
    }
}
