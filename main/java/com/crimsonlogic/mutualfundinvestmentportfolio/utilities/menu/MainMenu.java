package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu;

import java.util.Scanner;

import com.crimsonlogic.mutualfundinvestmentportfolio.services.admin.AdminService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investment.InvestmentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investor.InvestorService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund.MutualFundService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.payment.PaymentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.redemption.RedemptionService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportService;
//import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportStreamService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.sip.SIPService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.transaction.TransactionService;


public class MainMenu {

    private final Scanner sc = new Scanner(System.in);




    MutualFundService mutualFundService =
            new MutualFundService();

    PortfolioService portfolioService =
            new PortfolioService();
    TransactionService transactionService= new TransactionService();
    PaymentService paymentService= new PaymentService();
    SIPService sipService= new SIPService();



    InvestmentService investmentService =
            new InvestmentService(
                    mutualFundService,
                    portfolioService,
                    paymentService,
                    transactionService,
                    sipService);

//    RedemptionService redemptionService =
//            new RedemptionService(
//                    portfolioService,
//                    mutualFundService);
    RedemptionService redemptionService =
            new RedemptionService(
                    portfolioService);


    ReportService reportService= new ReportService( portfolioService,
            paymentService);
    InvestorService investorService =
            new InvestorService(
                    portfolioService,
                    investmentService);

//    ReportStreamService reportStreamService =
//            new ReportStreamService(
//                    investorService,
//                    mutualFundService,
//                    portfolioService,
//                    transactionService,
//                    sipService);

    AdminService adminService =
            new AdminService(
                    investorService,
                    mutualFundService,
                    portfolioService,
                    transactionService);


    public void displayMainMenu() {

        while (true) {

            System.out.println("\n=======================================");
            System.out.println(" MUTUAL FUND PORTFOLIO MANAGEMENT");
            System.out.println("=======================================");

            System.out.println("Please enter your role: ");

            System.out.println("1. Admin");

            System.out.println("2. Investor");

            System.out.println("0. Exit");

            System.out.print("Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1  -> {



                    System.out.print("User ID : ");

                    String userId = sc.next();

                    System.out.print("Password : ");

                    String password = sc.next();

                    if(adminService.authenticateAdmin(
                            userId,
                            password)){

                        new AdminMenu(
                                adminService,
                                redemptionService,
                                reportService
                               )
                                .displayMenu();
                    }
                }

                case 2 -> new InvestorMenu(investorService,redemptionService,reportService,investmentService)   .displayMenu();


                case 0 -> {

                    System.out.println("Thank You");

                    return;
                }

                default ->
                        System.out.println("Invalid Choice");
            }
        }
    }
}