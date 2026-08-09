package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu;

import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.HoldingDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.InvestorDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.MutualFundDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.PortfolioDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.SIPDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.TransactionDBService;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;

import com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices.HoldingStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices.InvestorStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices.MutualFundStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices.PortfolioStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices.SIPStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices.TransactionStreamService;

import java.util.List;
import java.util.Scanner;

public class ReportMenu {

    private final Scanner sc = new Scanner(System.in);

    // =========================================================
    // DB SERVICES
    // =========================================================

    private final InvestorDBService investorDBService =
            new InvestorDBService();

    private final SIPDBService sipDBService =
            new SIPDBService();

    private final MutualFundDBService mutualFundDBService =
            new MutualFundDBService();

    private final PortfolioDBService portfolioDBService =
            new PortfolioDBService();

    private final HoldingDBService holdingDBService =
            new HoldingDBService();

    private final TransactionDBService transactionDBService =
            new TransactionDBService();


    // =========================================================
    // STREAM SERVICES
    // =========================================================

    private final InvestorStreamService investorStreamService =
            new InvestorStreamService();

    private final SIPStreamService sipStreamService =
            new SIPStreamService();

    private final MutualFundStreamService mutualFundStreamService =
            new MutualFundStreamService();

    private final PortfolioStreamService portfolioStreamService =
            new PortfolioStreamService();

    private final HoldingStreamService holdingStreamService =
            new HoldingStreamService();

    private final TransactionStreamService transactionStreamService =
            new TransactionStreamService();


    // =========================================================
    // DISPLAY MENU
    // =========================================================

    public void displayMenu() {

        int choice;

        do {

            System.out.println("\n========== STREAM SERVICE ==========");

            System.out.println("\n------------ INVESTOR ------------");

            System.out.println("1. Get Active Investors");
            System.out.println("2. Group Investors By Risk Profile");
            System.out.println("3. Find Investor By ID");


            System.out.println("\n-------------- SIP ---------------");

            System.out.println("4. Get Active SIPs");
            System.out.println("5. Calculate Total SIP Investment");
            System.out.println("6. Get Overdue SIPs");
            System.out.println("7. Are All SIPs Active?");


            System.out.println("\n---------- MUTUAL FUNDS ----------");

            System.out.println("8. Filter Funds By Category");
            System.out.println("9. Get High Risk Funds");
            System.out.println("10. Sort Funds By NAV");
            System.out.println("11. Top 5 Performing Funds");
            System.out.println("12. Lowest Performing Fund");
            System.out.println("13. Highest NAV Fund");
            System.out.println("14. Group Funds By Category");
            System.out.println("15. Distinct Categories");
            System.out.println("16. Join Fund Names");


            System.out.println("\n----------- PORTFOLIO ------------");

            System.out.println("17. Total AUM");
            System.out.println("18. Count Holdings Per Portfolio");
            System.out.println("19. Highest Portfolio Value");


            System.out.println("\n---------- TRANSACTION -----------");

            System.out.println("20. Group Transactions By Type");
            System.out.println("21. Latest Transaction");
            System.out.println("22. Earliest Transaction");
            System.out.println("23. Has Failed Transactions");


            System.out.println("\n------------- SORTING ------------");

            System.out.println("25. Funds Sorted");
            System.out.println("26. Investor Sorted");
            System.out.println("27. Funds Sorted By Name");
            System.out.println("28. Investor Sorted By Name");
            System.out.println("29. Portfolios Sorted By Value");
            System.out.println("30. Transactions Sorted By Date");
            System.out.println("31. Transactions Sorted By Amount");


            System.out.println("\n0. Back");

            System.out.print("Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                // =================================================
                // INVESTOR
                // =================================================

                case 1 -> {

                    List<Investor> investors =
                            investorDBService.getAllInvestors();

                    investorStreamService
                            .getActiveInvestors(investors);
                }


                case 2 -> {

                    List<Investor> investors =
                            investorDBService.getAllInvestors();

                    investorStreamService
                            .groupInvestorsByRiskProfile(investors);
                }


                case 3 -> {

                    System.out.print("Enter Investor ID : ");

                    String investorId = sc.next();

                    List<Investor> investors =
                            investorDBService.getAllInvestors();

                    investorStreamService
                            .findInvestorById(
                                    investors,
                                    investorId);
                }


                // =================================================
                // SIP
                // =================================================

                case 4 -> {

                    List<SIP> sips =
                            sipDBService.getAllSIPs();

                    sipStreamService
                            .getOpenSIPs(sips);
                }


                case 5 -> {

                    List<SIP> sips =
                            sipDBService.getAllSIPs();

                    sipStreamService
                            .calculateTotalSIPInvestments(sips);
                }


                case 6 -> {

                    List<SIP> sips =
                            sipDBService.getAllSIPs();

                    sipStreamService
                            .getOverdueSIPs(sips);
                }


                case 7 -> {

                    List<SIP> sips =
                            sipDBService.getAllSIPs();

                    sipStreamService
                            .areAllSIPsActive(sips);
                }


                // =================================================
                // MUTUAL FUNDS
                // =================================================

                case 8 -> {

                    System.out.print("Enter Fund Category : ");

                    String category = sc.next();

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .filterFundsByCategory(
                                    funds,
                                    category);
                }


                case 9 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .getHighRiskFunds(funds);
                }


                case 10 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .sortFundsByNAV(funds);
                }


                case 11 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .getTop5PerformingFunds(funds);
                }


                case 12 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .getLowestPerformingFund(funds);
                }


                case 13 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .getHighestNAVFund(funds);
                }


                case 14 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .groupFundsByCategory(funds);
                }


                case 15 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .getDistinctCategories(funds);
                }


                case 16 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .joinFundNames(funds);
                }


                // =================================================
                // PORTFOLIO
                // =================================================

                case 17 -> {

                    List<Portfolio> portfolios =
                            portfolioDBService.getAllPortfolios();

                    List<Holding> holdings =
                            holdingDBService.getAllHoldings();

                    portfolioStreamService
                            .calculateTotalAUM(
                                    portfolios,
                                    holdings);
                }


                case 18 -> {

                    List<Holding> holdings =
                            holdingDBService.getAllHoldings();

                    holdingStreamService
                            .displayHoldingCount(holdings);
                }


                case 19 -> {

                    List<Portfolio> portfolios =
                            portfolioDBService.getAllPortfolios();

                    List<Holding> holdings =
                            holdingDBService.getAllHoldings();

                    portfolioStreamService
                            .getHighestPortfolioValue(
                                    portfolios,
                                    holdings);
                }


                // =================================================
                // TRANSACTION
                // =================================================

                case 20 -> {

                    List<Transaction> transactions =
                            transactionDBService
                                    .getAllTransactions();

                    transactionStreamService
                            .groupTransactionsByType(
                                    transactions);
                }


                case 21 -> {

                    List<Transaction> transactions =
                            transactionDBService
                                    .getAllTransactions();

                    transactionStreamService
                            .getLatestTransaction(
                                    transactions);
                }


                case 22 -> {

                    List<Transaction> transactions =
                            transactionDBService
                                    .getAllTransactions();

                    transactionStreamService
                            .getEarliestInvestment(
                                    transactions);
                }


                case 23 -> {

                    List<Transaction> transactions =
                            transactionDBService
                                    .getAllTransactions();

                    transactionStreamService
                            .hasFailedTransactions(
                                    transactions);
                }


                // =================================================
                // SORTING
                // =================================================

                case 25 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .displayFundsSortedByNameComparator(
                                    funds);
                }


                case 26 -> {

                    List<Investor> investors =
                            investorDBService.getAllInvestors();

                    investorStreamService
                            .displayInvestorsSortedByNameComparator(
                                    investors);
                }


                case 27 -> {

                    List<MutualFund> funds =
                            mutualFundDBService.getAllFunds();

                    mutualFundStreamService
                            .displayFundsSortedComparable(
                                    funds);
                }


                case 28 -> {

                    List<Investor> investors =
                            investorDBService.getAllInvestors();

                    investorStreamService
                            .displayInvestorsSortedComparable(
                                    investors);
                }


                case 29 -> {

                    List<Portfolio> portfolios =
                            portfolioDBService.getAllPortfolios();

                    List<Holding> holdings =
                            holdingDBService.getAllHoldings();

                    portfolioStreamService
                            .displayPortfoliosSortedByValue(
                                    portfolios,
                                    holdings);
                }


                case 30 -> {

                    List<Transaction> transactions =
                            transactionDBService
                                    .getAllTransactions();

                    transactionStreamService
                            .displayTransactionsSortedByDate(
                                    transactions);
                }


                case 31 -> {

                    List<Transaction> transactions =
                            transactionDBService
                                    .getAllTransactions();

                    transactionStreamService
                            .displayTransactionsSortedByAmount(
                                    transactions);
                }


                // =================================================
                // BACK
                // =================================================

                case 0 ->

                        System.out.println(
                                "Returning...");


                default ->

                        System.out.println(
                                "Invalid Choice");
            }

        } while (choice != 0);
    }
}