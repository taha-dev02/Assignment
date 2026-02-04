package com.portfolio;

import com.portfolio.model.ExchangeRate;
import com.portfolio.model.StockPosition;
import com.portfolio.model.Transaction;
import com.portfolio.service.CurrencyService;
import com.portfolio.service.PortfolioManager;
import com.portfolio.util.ReportBuilder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Main {

    public static void main(String[] args) {
        System.out.println("=".repeat(70));
        System.out.println("Multi-Currency Portfolio Tracker");
        System.out.println("=".repeat(70));

        try {
            // Initialize
            CurrencyService currencyService = new CurrencyService();
            PortfolioManager portfolioManager = new PortfolioManager(currencyService);

            loadRates(currencyService);

            List<Transaction> transactions = getTransactions();

            System.out.println("\nProcessing Transactions:");
            System.out.println("-".repeat(70));

            for (Transaction trans : transactions) {
                portfolioManager.executeTransaction(trans);
            }


            List<StockPosition> positions = portfolioManager.getActivePositions();
            ReportBuilder.printReport(positions);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void loadRates(CurrencyService service) {
        List<ExchangeRate> rates = new ArrayList<>();

        // January 2024 rates
        rates.add(new ExchangeRate(LocalDate.of(2024, 1, 15), "EUR", new BigDecimal("1.09")));
        rates.add(new ExchangeRate(LocalDate.of(2024, 1, 15), "GBP", new BigDecimal("1.27")));
        rates.add(new ExchangeRate(LocalDate.of(2024, 1, 15), "JPY", new BigDecimal("0.0067")));

        // February 2024 rates
        rates.add(new ExchangeRate(LocalDate.of(2024, 2, 20), "EUR", new BigDecimal("1.12")));


        // March 2024 rates
        rates.add(new ExchangeRate(LocalDate.of(2024, 3, 10), "EUR", new BigDecimal("1.08")));
        rates.add(new ExchangeRate(LocalDate.of(2024, 3, 10), "GBP", new BigDecimal("1.25")));

        service.loadRates(rates);
        System.out.println("Loaded " + rates.size() + " exchange rates\n");
    }


    private static List<Transaction> getTransactions() {
        List<Transaction> transactions = new ArrayList<>();


        transactions.add(new Transaction(
                LocalDate.of(2024, 1, 15),
                "AAPL",
                "BUY",
                100,
                new BigDecimal("150.00"),
                "USD"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 1, 15),
                "BMW",
                "BUY",
                50,
                new BigDecimal("90.00"),
                "EUR"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 1, 15),
                "SONY",
                "BUY",
                200,
                new BigDecimal("5000.00"),
                "JPY"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 1, 15),
                "VOD",
                "BUY",
                75,
                new BigDecimal("80.00"),
                "GBP"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 2, 20),
                "AAPL",
                "SELL",
                30,
                new BigDecimal("160.00"),
                "USD"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 2, 20),
                "BMW",
                "BUY",
                25,
                new BigDecimal("95.00"),
                "EUR"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 3, 10),
                "BMW",
                "SELL",
                100,
                new BigDecimal("100.00"),
                "EUR"
        ));


        transactions.add(new Transaction(
                LocalDate.of(2024, 3, 10),
                "SONY",
                "SELL",
                200,
                new BigDecimal("5500.00"),
                "JPY"
        ));

        return transactions;
    }
}