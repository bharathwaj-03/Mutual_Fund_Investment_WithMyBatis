package com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.PortfolioNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.HoldingDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.InvestorDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.PortfolioDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PortfolioService {

    //private final Map<String, Portfolio> portfolioMap =
        //    new ConcurrentHashMap<>();

    private final PortfolioDBService
            portfolioDBService =
            new PortfolioDBService();

    private final HoldingDBService
            holdingDBService =
            new HoldingDBService();
    private final InvestorDBService investorDBService=new InvestorDBService();



    PortfolioService portfolioService;



    public void createPortfolio(String userId) {

        Portfolio portfolio = new Portfolio();

        portfolio.setPortfolioId(
                IdGeneratorUtil.generatePortfolioId()
        );

        // Get the Investor object
        Investor investor =
                investorDBService.getInvestorByUserId(userId);

        portfolio.setInvestor(investor);

        portfolio.setLastActivityDate(
                DateUtil.getCurrentDate()
        );

        portfolioDBService.insertPortfolio(portfolio);
        System.out.println("Portfolio created successfully.");
    }

    public void updatePortfolio(String investorId,
                                Holding holding) {

        Portfolio portfolio = getPortfolio(investorId);

        if (portfolio == null) {
            System.out.println("Portfolio not found.");
            return;
        }

        // VERY IMPORTANT
        holding.setPortfolio(portfolio);

        holdingDBService.insertHolding(holding);

        portfolio.setLastActivityDate(LocalDate.now());

        portfolioDBService.updatePortfolio(portfolio);

        System.out.println("Portfolio updated successfully.");
    }

    public Portfolio getPortfolio(
            String investorId) {


        return portfolioDBService
                .getPortfolioByUserId(investorId);
    }

    public void displayPortfolio(
            String investorId) {

        Portfolio portfolio =
                portfolioDBService
                        .getPortfolioByUserId(investorId);;

        if (portfolio != null) {

            System.out.println(portfolio);

        } else {

            System.out.println(
                    "Portfolio not found."
            );
        }
    }
    public void displayHoldings(String investorId) {

        Portfolio portfolio = getPortfolio(investorId);

        if (portfolio == null) {
            System.out.println("Portfolio not found.");
            return;
        }

        List<Holding> holdings =
                holdingDBService
                        .getHoldingsByPortfolio(
                                portfolio.getPortfolioId());

        if (holdings.isEmpty()) {
            System.out.println("No Holdings Available.");
            return;
        }

        System.out.println("\n===== YOUR HOLDINGS =====");

        holdings.forEach(h -> {

            System.out.println("--------------------------------");

            System.out.println("Holding ID : "
                    + h.getHoldingId());

            System.out.println("Fund : "
                    + h.getMutualFund().getFundName());

            System.out.println("Category : "
                    + h.getMutualFund().getFundCategory());

            System.out.println("Units Owned : "
                    + h.getUnitsOwned());

            System.out.println("Average NAV : "
                    + h.getAverageNav());
        });
    }

    public void deletePortfolio(
            String investorId) {

        Portfolio portfolio =
                portfolioDBService
                        .getPortfolioByUserId(
                                investorId);

        if(portfolio!=null){

            portfolioDBService
                    .deletePortfolio(
                            portfolio.getPortfolioId());
        }
    }
    public Holding getHolding(String investorId,
                              String holdingId){

        Portfolio portfolio =
                getPortfolio(investorId);

        if(portfolio == null){

            return null;
        }

        return holdingDBService
                .getHoldingByPortfolioAndFund(
                        portfolio.getPortfolioId(),
                        holdingId);
    }
    public void updatePortfolioDate(
            Portfolio portfolio) {

        portfolioDBService.updatePortfolio(
                portfolio);
    }

    public double calculatePortfolioValue(String investorId) {

        Portfolio portfolio =
                portfolioDBService
                        .getPortfolioByUserId(investorId);

        if (portfolio == null) {
            return 0.0;
        }

        List<Holding> holdings =
                holdingDBService
                        .getHoldingsByPortfolio(
                                portfolio.getPortfolioId());

        return holdings.stream()
                .mapToDouble(
                        h -> h.getUnitsOwned()
                                * h.getMutualFund().getNav())
                .sum();
    }


    public void displayPortfolioDetails(String investorId) {

        Portfolio portfolio =
                portfolioDBService
                        .getPortfolioByUserId(investorId);

        if (portfolio == null) {
            System.out.println("\nPortfolio not found.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println("           MY PORTFOLIO");
        System.out.println("========================================");

        System.out.println("Portfolio ID     : "
                + portfolio.getPortfolioId());

        System.out.println("Investor ID      : "
                + portfolio.getInvestor().getUserId());

        System.out.println("Investor Name    : "
                + portfolio.getInvestor().getName());

        System.out.println("Last Activity    : "
                + portfolio.getLastActivityDate());

        System.out.println("\n--------------- HOLDINGS ---------------");

        List<Holding> holdings =
                holdingDBService.getHoldingsByPortfolio(
                        portfolio.getPortfolioId());

        if (holdings.isEmpty()) {

            System.out.println("No holdings available.");

        } else {

            for (Holding holding : holdings) {

                MutualFund fund =
                        holding.getMutualFund();

                System.out.println("\nHolding ID       : "
                        + holding.getHoldingId());

                System.out.println("Fund Name        : "
                        + fund.getFundName());

                System.out.println("Fund Category    : "
                        + fund.getFundCategory());

                System.out.println("Units Owned      : "
                        + String.format("%.4f",
                        holding.getUnitsOwned()));

                System.out.println("Invested Amount  : ₹"
                        + String.format("%.2f",
                        holding.getInvestedAmount()));

                System.out.println("Average NAV      : ₹"
                        + String.format("%.2f",
                        holding.getAverageNav()));
            }
        }

        System.out.println("========================================");
    }
}