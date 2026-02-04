package com.portfolio.model;

import java.math.BigDecimal;
import java.time.LocalDate;

// Stock transaction - buy or sell
public class Transaction {

    private LocalDate date;
    private String ticker;
    private String transactionType;
    private int shares;
    private BigDecimal pricePerShare;
    private String currency;

    public Transaction(LocalDate date, String ticker, String transactionType,
                       int shares, BigDecimal pricePerShare, String currency) {
        // Quick validation
        if (ticker == null || ticker.trim().isEmpty()) {
            throw new IllegalArgumentException("Ticker required");
        }
        if (shares <= 0) {
            throw new IllegalArgumentException("Shares must be positive");
        }

        this.date = date;
        this.ticker = ticker;
        this.transactionType = transactionType;
        this.shares = shares;
        this.pricePerShare = pricePerShare;
        this.currency = currency;
    }

    // Getters
    public LocalDate getDate() {
        return date;
    }

    public String getTicker() {
        return ticker;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public int getShares() {
        return shares;
    }

    public BigDecimal getPricePerShare() {
        return pricePerShare;
    }

    public String getCurrency() {
        return currency;
    }

    public boolean isBuy() {
        return "BUY".equalsIgnoreCase(transactionType);
    }

    public boolean isSell() {
        return "SELL".equalsIgnoreCase(transactionType);
    }

    @Override
    public String toString() {
        return String.format("%s %s %d %s @ %s %s",
                date, transactionType, shares, ticker, pricePerShare, currency);
    }
}