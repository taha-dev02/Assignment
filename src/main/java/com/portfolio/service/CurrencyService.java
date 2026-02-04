package com.portfolio.service;

import com.portfolio.model.ExchangeRate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Handles currency conversions
public class CurrencyService {

    private Map<String, BigDecimal> rateMap;

    public CurrencyService() {
        this.rateMap = new HashMap<>();
    }

    public void loadRates(List<ExchangeRate> rates) {
        for (ExchangeRate rate : rates) {
            rateMap.put(rate.getKey(), rate.getRateToUSD());
        }
    }

    public BigDecimal getRate(String currency, LocalDate date) {
        // USD is always 1.0
        if ("USD".equalsIgnoreCase(currency)) {
            return BigDecimal.ONE;
        }

        String key = currency + "-" + date.toString();
        BigDecimal rate = rateMap.get(key);

        if (rate == null) {
            throw new RuntimeException(
                    "Exchange rate not found for " + currency + " on " + date);
        }

        return rate;
    }

    // Convert to USD using formula: (shares * price) * rate
    public BigDecimal convertToUSD(int shares, BigDecimal pricePerShare,
                                   String currency, LocalDate date) {
        BigDecimal rate = getRate(currency, date);

        BigDecimal localAmount = pricePerShare.multiply(BigDecimal.valueOf(shares));
        BigDecimal usdAmount = localAmount.multiply(rate);

        return usdAmount.setScale(2, RoundingMode.HALF_UP);
    }
}