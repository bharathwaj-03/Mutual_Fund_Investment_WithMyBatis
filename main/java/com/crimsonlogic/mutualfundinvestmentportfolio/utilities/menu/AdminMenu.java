package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Admin;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.admin.AdminService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.redemption.RedemptionService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.report.ReportStreamService;
//import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.ScannerUtil;

import java.util.*;
public class AdminMenu {

    private final Scanner sc = new Scanner(System.in);

    private final AdminService adminService;
    private final RedemptionService redemptionService;
    private final ReportService reportService;
    private final ReportStreamService reportStreamService;

    private final ReportMenu reportMenu;
    private final Map<String, Admin> adminMap =
            new HashMap<>();

    public AdminMenu(AdminService adminService,RedemptionService redemptionService,ReportService reportService,ReportStreamService reportStreamService) {

        this.adminService = adminService;
        this.redemptionService=redemptionService;
        this.reportService=reportService;
        this.reportStreamService=reportStreamService;

        this.reportMenu =new ReportMenu(this.reportStreamService);


    }

//    private void initializeAdmins() {
//
//        Admin admin1 =
//                new Admin(
//                        "ADM001",
//                        "Deepak",
//                        "deepak@gmail.com",
//                        "9009009001",
//                        40,
//                        "deep@37",
//                        "*123#ADM");
//        Admin admin2 =
//                new Admin(
//                        "ADM002",
//                        "Deepak",
//                        "deepak@gmail.com",
//                        "9009009001",
//                        40,
//                        "deep@37",
//                        "*123#ADM");
//
//        Admin admin3 =
//                new Admin(
//                        "ADM003",
//                        "Deepak",
//                        "deepak@gmail.com",
//                        "9009009001",
//                        40,
//                        "deep@37",
//                        "*123#ADM");
//
//
//
//        adminMap.put(
//                admin1.getAdminCode(),
//                admin1);
//        adminMap.put(
//                admin2.getAdminCode(),
//                admin2);
//        adminMap.put(
//                admin3.getAdminCode(),
//                admin3);
//
//
//        System.out.println("Admin created");
//        System.out.println(adminMap.get("deep@37"));
//    }

    public void displayMenu() {

        int choice;

        do {

            System.out.println("\n========== ADMIN MENU ==========");

            System.out.println("1. Mutual Fund Management");
            System.out.println("2. View Investors");
            System.out.println("3. View Portfolios");
            System.out.println("4. View Transactions");
            System.out.println("5. View Redemptions");
            System.out.println("6. Portfolio Performance");
            System.out.println("7. Capital Gain Report");
            System.out.println("8. Investment Report");
            System.out.println("9. Report Stream Service");
            System.out.println("0. Logout");

            System.out.print("Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1 ->
                        new MutualFundMenu(adminService)
                                .displayMenu();

                case 2 ->
                        adminService.viewAllInvestors();

                case 3 ->
                        adminService.viewAllPortfolios();

                case 4 ->
                        adminService.viewAllTransactions();

                case 5 ->
                        redemptionService.viewAllRedemptions();

                case 6 -> {

                    adminService.viewAllInvestors();

                    System.out.print("\nEnter Investor ID : ");

                    reportService.viewPortfolioPerformance(
                            sc.next());
                }

                case 7 -> {

                    adminService.viewAllInvestors();

                    System.out.print("\nEnter Investor ID : ");

                    reportService.generateCapitalGainReport(
                            sc.next());
                }

                case 8 -> {

                    adminService.viewAllInvestors();

                    System.out.print("\nEnter Investor ID : ");

                    reportService.generateInvestmentReport(
                            sc.next());
                }

                case 9 ->
                        reportMenu.displayMenu();

                case 0 ->
                        System.out.println("Logged Out");

                default ->
                        System.out.println("Invalid Choice");
            }

        } while (choice != 0);
    }

}