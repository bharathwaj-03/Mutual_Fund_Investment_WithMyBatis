package com.crimsonlogic.mutualfundinvestmentportfolio.services.report;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.payment.PaymentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;

import java.util.*;

public class ReportService {

    private final PortfolioService portfolioService;
    private final PaymentService paymentService;

    public ReportService(PortfolioService portfolioService,
                         PaymentService paymentService) {

        this.portfolioService = portfolioService;
        this.paymentService = paymentService;


    }

    public void viewPortfolioPerformance(String investorId) {

        Portfolio portfolio =
                portfolioService.getPortfolio(investorId);

        if (portfolio == null) {

            System.out.println("Portfolio not found.");
            return;
        }

        System.out.println("\n========== PORTFOLIO PERFORMANCE ==========");

        double totalValue = 0;

        for (Holding holding : portfolio.getHoldings()) {

            double value =
                    holding.getUnitsOwned()
                            * holding.getMutualFund().getNav();

            totalValue += value;

            System.out.println("--------------------------------");

            System.out.println("Holding ID : "
                    + holding.getHoldingId());

            System.out.println("Fund : "
                    + holding.getMutualFund().getFundName());

            System.out.println("Units : "
                    + holding.getUnitsOwned());

            System.out.println("Current NAV : $"
                    + holding.getMutualFund().getNav());

            System.out.println("Current Value : $"
                    + value);
        }

        System.out.println("--------------------------------");

        System.out.println("Total Portfolio Value : $"
                + totalValue);
    }

    // ===============================
    // Capital Gain Report
    // ===============================

    public void generateCapitalGainReport(String investorId) {

        Portfolio portfolio =
                portfolioService.getPortfolio(investorId);

        if (portfolio == null) {

            System.out.println("Portfolio not found.");
            return;
        }

        System.out.println("\n========== CAPITAL GAIN REPORT ==========");

        double totalGain = 0;

        for (Holding holding : portfolio.getHoldings()) {

            double gain =
                    (holding.getMutualFund().getNav()
                            - holding.getAverageNav())
                            * holding.getUnitsOwned();

            totalGain += gain;

            System.out.println("--------------------------------");

            System.out.println("Fund : "
                    + holding.getMutualFund().getFundName());

            System.out.println("Purchase NAV : $"
                    + holding.getAverageNav());

            System.out.println("Current NAV : $"
                    + holding.getMutualFund().getNav());

            System.out.println("Capital Gain : $"
                    + gain);
        }

        System.out.println("--------------------------------");

        System.out.println("Total Capital Gain : $"
                + totalGain);
    }

    // ===============================
    // Investment Report
    // ===============================

    public void generateInvestmentReport(String investorId) {

        Portfolio portfolio =
                portfolioService.getPortfolio(investorId);

        if (portfolio == null) {

            System.out.println("Portfolio not found.");
            return;
        }

        System.out.println("\n========== INVESTMENT REPORT ==========");

        System.out.println("Investor ID : "
                + investorId);

        System.out.println("Portfolio ID : "
                + portfolio.getPortfolioId());

        System.out.println("Number of Holdings : "
                + portfolio.getHoldings().size());

        portfolio.getHoldings().forEach(System.out::println);

        System.out.println("--------------------------------");

        System.out.println("Portfolio Value : $"
                + portfolioService.calculatePortfolioValue(investorId));
    }




    public void generatePortfolioReport(Portfolio portfolio) {

        System.out.println("\n===== PORTFOLIO REPORT =====");

        System.out.println(
                "Portfolio Id : "
                        + portfolio.getPortfolioId()
        );

        portfolio.getHoldings()
                .forEach(System.out::println);

        double portfolioValue =
                calculatePortfolioValue(portfolio);

        System.out.println(
                "Current Portfolio Value : "
                        + portfolioValue
        );
    }

    public double calculatePortfolioValue(
            Portfolio portfolio) {

        return portfolio.getHoldings()
                .stream()
                .mapToDouble(holding ->
                        holding.getUnitsOwned()
                                * holding.getMutualFund()
                                .getNav())
                .sum();
    }

    public double calculateProfitLoss(
            Portfolio portfolio) {

        double currentValue =
                calculatePortfolioValue(
                        portfolio);

        double totalInvested =
                portfolio.getHoldings()
                        .stream()
                        .mapToDouble(
                                Holding::getInvestedAmount)
                        .sum();

        return currentValue - totalInvested;
    }

    public void generateCapitalGainReport(
            Portfolio portfolio) {

        System.out.println(
                "\n===== CAPITAL GAIN REPORT =====");

        double gain =
                calculateProfitLoss(
                        portfolio);

        System.out.println(
                "Capital Gain/Loss : "
                        + gain);
    }

    public void displayTopHolding(
            Portfolio portfolio) {

        Optional<Holding> holdingOptional =
                portfolio.getHoldings()
                        .stream()
                        .max(
                                Comparator.comparingDouble(
                                        Holding::getInvestedAmount
                                )
                        );

        holdingOptional.ifPresent(holding -> {

            System.out.println(
                    "\nTop Holding : ");

            System.out.println(
                    holding);
        });
    }

    public void displayHighestNAVFund(
            List<Holding> holdings) {

        Optional<Holding> holdingOptional =
                holdings.stream()
                        .max(
                                Comparator.comparingDouble(
                                        h -> h.getMutualFund()
                                                .getNav()
                                )
                        );

        holdingOptional.ifPresent(holding -> {

            System.out.println(
                    "\nHighest NAV Fund");

            System.out.println(
                    holding.getMutualFund()
            );
        });
    }

    public void displayLowestNAVFund(
            List<Holding> holdings) {

        Optional<Holding> holdingOptional =
                holdings.stream()
                        .min(
                                Comparator.comparingDouble(
                                        h -> h.getMutualFund()
                                                .getNav()
                                )
                        );

        holdingOptional.ifPresent(holding -> {

            System.out.println(
                    "\nLowest NAV Fund");

            System.out.println(
                    holding.getMutualFund()
            );
        });
    }

    public void generateInvestorReport(
            Investor investor,
            Portfolio portfolio) {

        System.out.println(
                "\n===== INVESTOR REPORT =====");

        System.out.println(
                "Investor Id : "
                        + investor.getUserId());

        System.out.println(
                "Investor Name : "
                        + investor.getName());

        System.out.println(
                "Email : "
                        + investor.getEmail());

        System.out.println(
                "Portfolio Value : "
                        + calculatePortfolioValue(
                        portfolio));

        System.out.println(
                "Profit/Loss : "
                        + calculateProfitLoss(
                        portfolio));
    }

    public long getTotalFundsInvested(
            Portfolio portfolio) {

        return portfolio.getHoldings()
                .stream()
                .count();
    }

    public double getTotalInvestmentAmount(
            Portfolio portfolio) {

        return portfolio.getHoldings()
                .stream()
                .mapToDouble(
                        Holding::getInvestedAmount)
                .sum();
    }

    public void displayPortfolioSummary(
            Portfolio portfolio) {

        System.out.println(
                "\n===== PORTFOLIO SUMMARY =====");

        System.out.println(
                "Total Funds : "
                        + getTotalFundsInvested(
                        portfolio));

        System.out.println(
                "Invested Amount : "
                        + getTotalInvestmentAmount(
                        portfolio));

        System.out.println(
                "Current Value : "
                        + calculatePortfolioValue(
                        portfolio));

        System.out.println(
                "Profit/Loss : "
                        + calculateProfitLoss(
                        portfolio));
    }
    public void generateRiskProfileReport(
            List<Investor> investors) {

        System.out.println(
                "\n===== RISK PROFILE REPORT =====");

        if (investors == null || investors.isEmpty()) {

            System.out.println(
                    "No investors available."
            );

            return;
        }

        investors.forEach(investor -> {

            System.out.println(
                    "\nInvestor Id : "
                            + investor.getUserId());

            System.out.println(
                    "Investor Name : "
                            + investor.getName());

            System.out.println(
                    "Risk Profile : "
                            + investor.getRiskProfile());
        });
    }


}



