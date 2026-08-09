package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu;

import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.InvestorDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investment.InvestmentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investor.InvestorService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.redemption.RedemptionService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportService;
//import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.security.PasswordUtil;
//import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.ScannerUtil;

import java.util.Scanner;

public class InvestorMenu {


    private final Scanner sc = new Scanner(System.in);
    private final InvestorService investorService;
    private final  RedemptionService redemptionService;
    private final ReportService reportService;
   private final InvestorDBService investorDBService=new InvestorDBService();

private final InvestmentService investmentService;

    private final ReportMenu reportMenu;
    //private final ReportStreamService reportStreamService;

    public InvestorMenu(InvestorService investorService,
                        RedemptionService redemptionService,
                        ReportService reportService ,InvestmentService investmentService) {

        this.investorService = investorService;
        this.redemptionService = redemptionService;
        this.reportService = reportService;
//        this.reportStreamService=reportStreamService;
        this.investmentService=investmentService;

   this.reportMenu =new ReportMenu();
    }

    public void displayMenu() {

        int choice;

        do {

            System.out.println("\n========== INVESTOR ==========");

            System.out.println("1. New Investor");
            System.out.println("2. Existing Investor");
            System.out.println("3. Redeem Units");
            System.out.println("4. View Portfolio Performance");
            System.out.println("5. View Capital Gain Report");
            System.out.println("6. View Investment Report");
//            System.out.println("7. Report Stream Service");

            System.out.println("0. Back");

            System.out.print("Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1 ->
                        investorService.registerInvestor();


                case 2 -> {

                    Investor investor = investorService.existingInvestor();

                    if (investor != null) {

                        investmentService.startInvestment(investor);
                    }
                }

                case 3 -> {

                    System.out.print("Enter Investor ID : ");
                    String investorId = sc.next();

                    redemptionService.redeemUnits(investorId);
                }

                case 4 -> {

                    System.out.print("Enter Investor ID : ");
                    reportService.viewPortfolioPerformance(sc.next());
                }

                case 5 -> {

                    System.out.print("Enter Investor ID : ");
                    reportService.generateCapitalGainReport(sc.next());
                }

                case 6 -> {

                    System.out.print("Enter Investor ID : ");
                    reportService.generateInvestmentReport(sc.next());
                }
//
                case 7 -> {

                    System.out.print("Enter Investor ID : ");
                    reportMenu.displayMenu();
                }

                case 0 ->
                        System.out.println("Returning...");

                default ->
                        System.out.println("Invalid Choice");
            }

        } while (choice != 0);
    }


}