package com.portfolio.service;

import com.portfolio.model.StockPosition;
import com.portfolio.model.Transaction;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Manages portfolio and transactions
public class PortfolioManager {

    private Map<String, StockPosition> positions;
    private CurrencyService currencyService;

    public PortfolioManager(CurrencyService currencyService) {
        this.positions = new HashMap<>();
        this.currencyService = currencyService;
    }

    public void executeTransaction(Transaction trans) {
        try {
            BigDecimal usdAmount = currencyService.convertToUSD(
                    trans.getShares(),
                    trans.getPricePerShare(),
                    trans.getCurrency(),
                    trans.getDate()
            );

            StockPosition position = positions.get(trans.getTicker());
            if (position == null) {
                position = new StockPosition(trans.getTicker());
                positions.put(trans.getTicker(), position);
            }

            if (trans.isBuy()) {
                handleBuy(trans, position, usdAmount);
            } else if (trans.isSell()) {
                handleSell(trans, position, usdAmount);
            }

        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage() + " - Skipping transaction");
        }
    }

    private void handleBuy(Transaction trans, StockPosition position, BigDecimal usdAmount) {
        position.addShares(trans.getShares(), usdAmount);

        System.out.printf("✓ BUY:  %4d %-6s @ %8s %3s = $%,12.2f (Total: %4d shares, $%,12.2f)%n",
                trans.getShares(),
                trans.getTicker(),
                trans.getPricePerShare(),
                trans.getCurrency(),
                usdAmount,
                position.getTotalShares(),
                position.getTotalInvestedUSD()
        );
    }

    private void handleSell(Transaction trans, StockPosition position, BigDecimal usdAmount) {
        if (!position.canSell(trans.getShares())) {
            System.err.printf("✗ ERROR: Can't sell %d shares of %s. Only %d available.%n",
                    trans.getShares(),
                    trans.getTicker(),
                    position.getTotalShares()
            );
            return;
        }

        position.removeShares(trans.getShares(), usdAmount);

        System.out.printf("✓ SELL: %4d %-6s @ %8s %3s = $%,12.2f (Total: %4d shares, $%,12.2f)%n",
                trans.getShares(),
                trans.getTicker(),
                trans.getPricePerShare(),
                trans.getCurrency(),
                usdAmount,
                position.getTotalShares(),
                position.getTotalInvestedUSD()
        );
    }

    public List<StockPosition> getActivePositions() {
        List<StockPosition> activePositions = new ArrayList<>();

        for (StockPosition position : positions.values()) {
            if (position.hasShares()) {
                activePositions.add(position);
            }
        }

        // Sort by ticker name
        activePositions.sort((p1, p2) -> p1.getTicker().compareTo(p2.getTicker()));

        return activePositions;
    }

    public BigDecimal getTotalValue() {
        BigDecimal total = BigDecimal.ZERO;
        for (StockPosition position : positions.values()) {
            if (position.hasShares()) {
                total = total.add(position.getTotalInvestedUSD());
            }
        }
        return total;
    }
}