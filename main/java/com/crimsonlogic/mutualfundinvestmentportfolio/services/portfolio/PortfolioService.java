package com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.PortfolioNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.HoldingDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.PortfolioDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;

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



    PortfolioService portfolioService;



    public void createPortfolio(
            String investorId) {
        Portfolio portfolio= new Portfolio();
        portfolio.setInvestorId(investorId);
        portfolio.setPortfolioId(IdGeneratorUtil.generatePortfolioId());
      //  portfolio.setLastActivityDate(DateUtil.getCurrentDate());
        portfolio.setLastActivityDate(
                LocalDate.now());

        portfolioDBService
                .updatePortfolio(portfolio);

        portfolioDBService
                .insertPortfolio(portfolio);

        System.out.println(
                "Portfolio created successfully."
        );
        System.out.println(portfolio);
    }

    public void updatePortfolio(String investorId,
                                Holding holding){

        Portfolio portfolio =
                getPortfolio(investorId);

        if(portfolio==null){

            System.out.println("Portfolio not found.");
            return;
        }

//        portfolio.getHoldings().add(holding);
        holding.setPortfolioId(
                portfolio.getPortfolioId());

        holdingDBService
                .insertHolding(holding);

        portfolio.setLastActivityDate(
                LocalDate.now());

        portfolioDBService
                .updatePortfolio(portfolio);

        portfolio.setLastActivityDate(LocalDate.now());

        System.out.println("Portfolio updated successfully.");

//        System.out.println("Object: "+portfolio);
        System.out.println("Portfolio Map: "+portfolioMap);
    }

    public Portfolio getPortfolio(
            String investorId) {
        try{
            if (portfolioMap.get(investorId)==null){

                throw  new PortfolioNotFoundException("Enter investorId doesnt have portfolio,enter valid investorId");

            }



        }catch (Exception e){
            System.out.println(e.getMessage());
        }

        return portfolioDBService
                .getPortfolioByUserId(investorId);;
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

        if (portfolio.getHoldings().isEmpty()) {

            System.out.println("No Holdings Available.");
            return;
        }

        System.out.println("\n===== YOUR HOLDINGS =====");

        portfolio.getHoldings().forEach(h -> {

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

    public double calculatePortfolioValue(
            String investorId) {

        Portfolio portfolio =
                portfolioMap.get(investorId);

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


    public Map<String, Portfolio> getPortfolioMap() {
        return portfolioMap;
    }
}