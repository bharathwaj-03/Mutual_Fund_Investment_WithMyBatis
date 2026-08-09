package com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class PortfolioStreamService {


    // Total AUM

    public void calculateTotalAUM(
            List<Portfolio> portfolios,
            List<Holding> holdings) {

        double totalAUM =
                holdings.stream()
                        .mapToDouble(h ->
                                h.getUnitsOwned()
                                        * h.getMutualFund().getNav())
                        .sum();

        System.out.println(
                "\n===== TOTAL AUM =====");

        System.out.println(
                "Total AUM : ₹"
                        + String.format("%.2f", totalAUM));
    }


    // Average Portfolio Return

    public double calculateAveragePortfolioReturn(
            List<Portfolio> portfolios) {

        return portfolios.stream()
                .mapToDouble(portfolio -> {

                    double currentValue =
                            portfolio.getHoldings()
                                    .stream()
                                    .mapToDouble(holding ->
                                            holding.getUnitsOwned()
                                                    * holding.getMutualFund()
                                                    .getNav())
                                    .sum();

                    double investedAmount =
                            portfolio.getHoldings()
                                    .stream()
                                    .mapToDouble(
                                            Holding::getInvestedAmount)
                                    .sum();

                    return currentValue - investedAmount;

                })
                .average()
                .orElse(0.0);
    }


    // Count Holdings

    public Map<String, Long>
    countHoldingsPerPortfolio(
            List<Portfolio> portfolios) {

        return portfolios.stream()
                .collect(
                        Collectors.toMap(
                                Portfolio::getPortfolioId,
                                portfolio ->
                                        (long) portfolio
                                                .getHoldings()
                                                .size()
                        )
                );
    }


    // Highest Portfolio Value

    public void getHighestPortfolioValue(
            List<Portfolio> portfolios,
            List<Holding> holdings) {

        Map<String, Double> portfolioValues =
                holdings.stream()
                        .collect(Collectors.groupingBy(
                                h -> h.getPortfolio()
                                        .getPortfolioId(),

                                Collectors.summingDouble(
                                        h -> h.getUnitsOwned()
                                                * h.getMutualFund()
                                                .getNav()
                                )
                        ));

        if (portfolioValues.isEmpty()) {

            System.out.println(
                    "No portfolio holdings available.");

            return;
        }

        Map.Entry<String, Double> highest =
                portfolioValues.entrySet()
                        .stream()
                        .max(Map.Entry.comparingByValue())
                        .orElse(null);

        System.out.println(
                "\n===== HIGHEST PORTFOLIO VALUE =====");

        System.out.println(
                "Portfolio ID : "
                        + highest.getKey());

        System.out.println(
                "Portfolio Value : ₹"
                        + String.format(
                        "%.2f",
                        highest.getValue()));
    }




    // Inactive Portfolios

    public List<Portfolio>
    getInactivePortfolios(
            List<Portfolio> portfolios) {

        return portfolios.stream()
                .filter(portfolio ->
                        portfolio.getLastActivityDate()
                                .isBefore(
                                        java.time.LocalDate.now()
                                                .minusMonths(6)))
                .toList();
    }


    // Profit / Loss Partition

    public Map<Boolean, List<Portfolio>>
    partitionProfitLossPortfolios(
            List<Portfolio> portfolios) {

        return portfolios.stream()
                .collect(
                        Collectors.partitioningBy(
                                portfolio -> {

                                    double currentValue =
                                            portfolio.getHoldings()
                                                    .stream()
                                                    .mapToDouble(
                                                            holding ->
                                                                    holding.getUnitsOwned()
                                                                            * holding.getMutualFund()
                                                                            .getNav())
                                                    .sum();

                                    double invested =
                                            portfolio.getHoldings()
                                                    .stream()
                                                    .mapToDouble(
                                                            Holding::getInvestedAmount)
                                                    .sum();

                                    return currentValue > invested;
                                }
                        )
                );
    }

    public void displayPortfoliosSortedByValue(
            List<Portfolio> portfolios,
            List<Holding> holdings) {

        Map<String, Double> portfolioValues =
                holdings.stream()
                        .collect(Collectors.groupingBy(
                                h -> h.getPortfolio()
                                        .getPortfolioId(),

                                Collectors.summingDouble(
                                        h -> h.getUnitsOwned()
                                                * h.getMutualFund()
                                                .getNav()
                                )
                        ));

        System.out.println(
                "\n===== PORTFOLIOS SORTED BY VALUE =====");

        portfolioValues.entrySet()
                .stream()
                .sorted(
                        Map.Entry
                                .<String, Double>comparingByValue()
                                .reversed()
                )
                .forEach(entry -> {

                    System.out.println(
                            "Portfolio ID : "
                                    + entry.getKey());

                    System.out.println(
                            "Portfolio Value : ₹"
                                    + String.format(
                                    "%.2f",
                                    entry.getValue()));

                    System.out.println(
                            "--------------------------------");
                });
    }
}