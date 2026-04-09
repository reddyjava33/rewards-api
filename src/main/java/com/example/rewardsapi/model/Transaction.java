package com.example.rewardsapi.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {

    private final Long id;
    private final String customerId;
    private final String customerName;
    private final BigDecimal amount;
    private final LocalDate transactionDate;

    public Transaction(Long id, String customerId, String customerName, BigDecimal amount, LocalDate transactionDate) {
        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.amount = amount;
        this.transactionDate = transactionDate;
    }

    public Long getId() {
        return id;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }
}
