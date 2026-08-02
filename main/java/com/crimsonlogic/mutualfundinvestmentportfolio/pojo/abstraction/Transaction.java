package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction;

import java.time.LocalDateTime;

public abstract class Transaction {

    private String transactionId;
    private double amount;
    private LocalDateTime transactionDateTime;

    private String transactionStatus;

    private String transactionType;

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public String getTransactionStatus() {
        return transactionStatus;
    }

    public void setTransactionStatus(String transactionStatus) {
        this.transactionStatus = transactionStatus;
    }

    public Transaction() {
    }

    public Transaction(String transactionId,
                       double amount,
                       LocalDateTime transactionDateTime) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.transactionDateTime = transactionDateTime;
    }

    public abstract void executeTransaction();

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTransactionDateTime() {
        return transactionDateTime;
    }

    public void setTransactionDateTime(LocalDateTime transactionDateTime) {
        this.transactionDateTime = transactionDateTime;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionId=" + transactionId +
                ", amount=" + amount +
                ", transactionDateTime=" + transactionDateTime +
                ", transactionStatus='" + transactionStatus + '\'' +
                ", transactionType='" + transactionType + '\'' +
                '}';
    }
}