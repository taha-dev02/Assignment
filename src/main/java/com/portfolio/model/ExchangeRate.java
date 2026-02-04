package com.portfolio.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ExchangeRate {

    private LocalDate date;
    private String currencyCode;
    private BigDecimal rateToUSD;

    public ExchangeRate(LocalDate date, String currencyCode, BigDecimal rateToUSD) {
        this.date = date;
        this.currencyCode = currencyCode;
        this.rateToUSD = rateToUSD;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public BigDecimal getRateToUSD() {
        return rateToUSD;
    }

    // Key format: "EUR-2024-01-15"
    public String getKey() {
        return currencyCode + "-" + date.toString();
    }
}