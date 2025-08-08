package com.example.syscontable;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class JournalEntry {
    private Date date;
    private String description;
    private List<Transaction> transactions;

    public JournalEntry(Date date, String description) {
        this.date = date;
        this.description = description;
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        this.transactions.add(transaction);
    }

    public Date getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    /**
     * Checks if the journal entry is balanced.
     * A balanced entry has equal total debits and credits, and the total is not zero.
     * @return true if the entry is balanced, false otherwise.
     */
    public boolean isBalanced() {
        BigDecimal totalDebits = BigDecimal.ZERO;
        BigDecimal totalCredits = BigDecimal.ZERO;

        for (Transaction transaction : transactions) {
            if (transaction.getType() == Transaction.TransactionType.DEBIT) {
                totalDebits = totalDebits.add(transaction.getAmount());
            } else {
                totalCredits = totalCredits.add(transaction.getAmount());
            }
        }

        // A balanced entry must have equal debits and credits, and the total must not be zero.
        return totalDebits.compareTo(BigDecimal.ZERO) > 0 && totalDebits.compareTo(totalCredits) == 0;
    }
}
