package com.example.syscontable;

import java.math.BigDecimal;

public class Transaction {
    private Account account;
    private TransactionType type;
    private BigDecimal amount;

    public enum TransactionType {
        DEBIT,
        CREDIT
    }

    public Transaction(Account account, TransactionType type, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Amount cannot be negative.");
        }
        this.account = account;
        this.type = type;
        this.amount = amount;
    }

    public Account getAccount() {
        return account;
    }

    public TransactionType getType() {
        return type;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
