package com.mbtc.account.entity;

public enum AccountType {
    S("Saving"),
    C("Checking");
    private final String value;
    AccountType(String value){
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
