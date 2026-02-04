package com.portfolio.util;

import com.portfolio.model.StockPosition;

import java.math.BigDecimal;
import java.util.List;

// Generates portfolio reports
public class ReportBuilder {

    public static void printReport(List<StockPosition> positions) {
        if (positions == null || positions.isEmpty()) {
            printEmptyReport();
            return;
        }

        System.out.println("\n" + "=".repeat(80));
        System.out.println("PORTFOLIO SUMMARY REPORT");
        System.out.println("=".repeat(80));
        System.out.printf("%-12s %18s %25s%n",
                "TICKER",
                "TOTAL SHARES",
                "NET INVESTMENT (USD)"
        );
        System.out.println("-".repeat(80));

        BigDecimal grandTotal = BigDecimal.ZERO;
        int totalShares = 0;

        for (StockPosition position : positions) {
            System.out.printf("%-12s %,18d %,25.2f%n",
                    position.getTicker(),
                    position.getTotalShares(),
                    position.getTotalInvestedUSD()
            );

            grandTotal = grandTotal.add(position.getTotalInvestedUSD());
            totalShares += position.getTotalShares();
        }

        System.out.println("-".repeat(80));
        System.out.printf("%-12s %,18d %,25.2f%n",
                "TOTAL",
                totalShares,
                grandTotal
        );
        System.out.println("=".repeat(80));
        System.out.println("Portfolio contains " + positions.size() + " stock(s)");
        System.out.println("=".repeat(80));
    }

    private static void printEmptyReport() {
        System.out.println("\n" + "=".repeat(80));
        System.out.println("PORTFOLIO SUMMARY REPORT");
        System.out.println("=".repeat(80));
        System.out.println("\nNo positions in portfolio.\n");
        System.out.println("=".repeat(80));
    }
}