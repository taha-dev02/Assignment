package com.portfolio.model;

import java.math.BigDecimal;

// Current holdings for a stock
public class StockPosition {

    private String ticker;
    private int totalShares;
    private BigDecimal totalInvestedUSD;

    public StockPosition(String ticker) {
        this.ticker = ticker;
        this.totalShares = 0;
        this.totalInvestedUSD = BigDecimal.ZERO;
    }

    // For BUY transactions
    public void addShares(int quantity, BigDecimal usdAmount) {
        this.totalShares += quantity;
        this.totalInvestedUSD = this.totalInvestedUSD.add(usdAmount);
    }

    // For SELL transactions
    public void removeShares(int quantity, BigDecimal usdAmount) {
        if (quantity > this.totalShares) {
            throw new IllegalStateException(
                    "Can't sell " + quantity + " shares. Only have " + totalShares);
        }
        this.totalShares -= quantity;
        this.totalInvestedUSD = this.totalInvestedUSD.subtract(usdAmount);
    }

    public boolean canSell(int quantity) {
        return this.totalShares >= quantity;
    }

    public boolean hasShares() {
        return this.totalShares > 0;
    }

    public String getTicker() {
        return ticker;
    }

    public int getTotalShares() {
        return totalShares;
    }

    public BigDecimal getTotalInvestedUSD() {
        return totalInvestedUSD;
    }

    @Override
    public String toString() {
        return ticker + ": " + totalShares + " shares, $" + totalInvestedUSD;
    }
}