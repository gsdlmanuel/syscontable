package com.example.syscontable;

public class Account {
    private String accountNumber;
    private String accountName;
    private AccountType type;

    public enum AccountType {
        ASSET,
        LIABILITY,
        EQUITY,
        REVENUE,
        EXPENSE
    }

    public Account(String accountNumber, String accountName, AccountType type) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.type = type;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public AccountType getType() {
        return type;
    }
}
