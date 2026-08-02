package com.crimsonlogic.mutualfundinvestmentportfolio.services.redemption;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InsufficientUnitsException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.RedemptionNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Redemption;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund.MutualFundService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class RedemptionService {

    private final List<Redemption> redemptionList =
            new ArrayList<>();

    private final PortfolioService portfolioService;

    private final MutualFundService mutualFundService;

    private final Scanner sc = new Scanner(System.in);

    public RedemptionService(
            PortfolioService portfolioService,
            MutualFundService mutualFundService) {

        this.portfolioService = portfolioService;
        this.mutualFundService = mutualFundService;
    }

    public void redeemUnits(String investorId) {

        Portfolio portfolio =
                portfolioService.getPortfolio(investorId);

        if (portfolio == null) {

            System.out.println("Portfolio not found.");

            return;
        }

        if (portfolio.getHoldings().isEmpty()) {

            System.out.println("No Holdings Available.");

            return;
        }

        System.out.println("\n========== YOUR HOLDINGS ==========");

        portfolio.getHoldings().forEach(h -> {

            System.out.println("--------------------------------");

            System.out.println("Holding ID : "
                    + h.getHoldingId());

            System.out.println("Fund Name : "
                    + h.getMutualFund().getFundName());

            System.out.println("Fund Category : "
                    + h.getMutualFund().getFundCategory());

            System.out.println("Units Owned : "
                    + h.getUnitsOwned());

            System.out.println("Average NAV : "
                    + h.getAverageNav());

        });

        System.out.print("\nEnter Holding ID : ");

        String holdingId = sc.next();

        Holding holding =
                portfolioService.getHolding(
                        investorId,
                        holdingId);

        if (holding == null) {

            System.out.println("Holding Not Found.");

            return;
        }

        System.out.print("Enter Units To Redeem : ");

        double units = sc.nextDouble();

        try{
            if (units <= 0) {

                System.out.println("Invalid Units.");
                throw  new InsufficientUnitsException("Units to redeem entered is abnormal.Enter valid units");

            }
        }catch (Exception e){
            System.out.println(e.getMessage());
            return;
        }



        try{
            if (units > holding.getUnitsOwned()) {

                throw  new InsufficientUnitsException("Units to redeem entered is higher than units owned. Enter valid units");


            }
        }catch (Exception e){
            System.out.println(e.getMessage());
            return;
        }


        int currentNav =
                mutualFundService.getCurrentNav(
                        holding.getMutualFund().getFundCategory(),
                        holding.getMutualFund().getFundName());

        double redemptionAmount =
                units * currentNav;

        holding.setUnitsOwned(
                holding.getUnitsOwned() - units);

        if (holding.getUnitsOwned() == 0) {

            portfolio.getHoldings().remove(holding);
        }

        portfolio.setLastActivityDate(
                LocalDate.now());

        Redemption redemption =
                new Redemption();

        redemption.setActivityId(
                System.currentTimeMillis());

        redemption.setInvestorId(
                investorId);

        redemption.setFundId(
                holding.getMutualFund().getFundId());

        redemption.setUnitsRedeemed(
                units);

        redemption.setAmount(
                redemptionAmount);

        redemption.setActivityDate(
                LocalDate.now());

        redemptionList.add(
                redemption);

        System.out.println();

        System.out.println("========== REDEMPTION SUCCESSFUL ==========");

        System.out.println("Fund Name : "
                + holding.getMutualFund().getFundName());

        System.out.println("Units Redeemed : "
                + units);

        System.out.println("Current NAV : $"
                + currentNav);

        System.out.println("Redemption Amount : $"
                + redemptionAmount);

        System.out.println("Remaining Units : "
                + holding.getUnitsOwned());

        System.out.println();
    }

    public void viewAllRedemptions() {

        try{
            if (redemptionList.isEmpty()) {

                throw new RedemptionNotFoundException("Redemptiom not found or redemption list is empty");

            }
        }catch (Exception e){
            System.out.println(e.getMessage());
        }


        redemptionList.forEach(System.out::println);
    }

    public List<Redemption> getRedemptionList() {

        return redemptionList;
    }
}