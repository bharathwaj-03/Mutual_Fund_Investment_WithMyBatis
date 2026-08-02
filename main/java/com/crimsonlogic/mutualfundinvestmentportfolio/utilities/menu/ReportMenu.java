package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu;

import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportStreamService;
//import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.ScannerUtil;

import java.util.Scanner;

public class ReportMenu {


    private final Scanner sc = new Scanner(System.in);

    private final ReportStreamService reportStreamService;

    public ReportMenu(ReportStreamService reportStreamService) {
        this.reportStreamService = reportStreamService;
    }


    public void displayMenu() {

        int choice;

        do {

            System.out.println("\n========== STREAM SERVICE ==========");

            System.out.println("------------ INVESTOR ------------");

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

            System.out.println("\n------------- Sorting of Funds,Transaction,Investors ----------------");
            System.out.println("25. Funds Sorted");
            System.out.println("26. Investor Sorted");
            System.out.println("27. Funds sorted by name");
            System.out.println("28. Investor sorted by name");

            System.out.println("29. Portfolios Sorted By Value");
            System.out.println("30. Transactions Sorted By Date");
            System.out.println("31. Transactions Sorted By Amount");


            System.out.println("0. Back");

            System.out.print("Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1 -> reportStreamService.displayActiveInvestors();

                case 2 -> reportStreamService.displayInvestorsByRiskProfile();

                case 3 -> reportStreamService.displayInvestorById();

                case 4 -> reportStreamService.displayOpenSIPs();

                case 5 -> reportStreamService.displayTotalSIPInvestment();

                case 6 -> reportStreamService.displayOverdueSIPs();

                case 7 -> reportStreamService.displayAllSIPsActive();

                case 8 -> reportStreamService.displayFundsByCategory();

                case 9 -> reportStreamService.displayHighRiskFunds();

                case 10 -> reportStreamService.displayFundsSortedByNAV();

                case 11 -> reportStreamService.displayTop5Funds();

                case 12 -> reportStreamService.displayLowestFund();

                case 13 -> reportStreamService.displayHighestNAVFund();

                case 14 -> reportStreamService.displayFundsGroupedByCategory();

                case 15 -> reportStreamService.displayDistinctCategories();

                case 16 -> reportStreamService.displayJoinedFundNames();

                case 17 -> reportStreamService.displayTotalAUM();

                case 18 -> reportStreamService.displayHoldingCount();

                case 19 -> reportStreamService.displayHighestPortfolio();

                case 20 -> reportStreamService.displayTransactionsByType();

                case 21 -> reportStreamService.displayLatestTransaction();

                case 22 -> reportStreamService.displayEarliestTransaction();

                case 23 -> reportStreamService.displayFailedTransactions();

//                case 24 -> reportStreamService.displayNAVSummary();

                case 25 -> reportStreamService.displayFundsSortedByNameComparator();

                case 26 -> reportStreamService.displayInvestorsSortedByNameComparator();

                case 27 -> reportStreamService.displayFundsSortedComparable();

                case 28 -> reportStreamService.displayInvestorsSortedComparable();

                case 29 ->reportStreamService.displayPortfoliosSortedByValue();
                case 30-> reportStreamService.displayTransactionsSortedByDate();
                case 31-> reportStreamService.displayTransactionsSortedByAmount();


                case 0 -> System.out.println("Returning...");

                default -> System.out.println("Invalid Choice");
            }

        } while (choice != 0);
    }
}