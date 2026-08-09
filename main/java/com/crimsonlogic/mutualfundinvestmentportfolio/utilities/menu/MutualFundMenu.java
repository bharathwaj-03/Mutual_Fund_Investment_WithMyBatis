package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.menu;

import com.crimsonlogic.mutualfundinvestmentportfolio.services.admin.AdminService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund.MutualFundService;

import java.util.Scanner;

public class MutualFundMenu {

    private MutualFundService mutualFundService =
            new MutualFundService();
    private final AdminService adminService;
    public MutualFundMenu(AdminService adminService) {

        this.adminService = adminService;
    }

    private Scanner sc =
            new Scanner(System.in);

    public void displayMenu() {

        while(true){

            System.out.println("\n===== MUTUAL FUND CATEGORY =====");

            System.out.println("1. Debt Funds");
            System.out.println("2. Equity Funds");
            System.out.println("3. Hybrid Funds");
            System.out.println("0. Back");

            int categoryChoice = sc.nextInt();

            if(categoryChoice==0)
                return;

            showCrudMenu(categoryChoice);
        }
    }

    private void showCrudMenu(int categoryChoice){

        while(true){

            System.out.println("\n===== MUTUAL FUND MENU =====");

            System.out.println("1. Add Fund");
            System.out.println("2. Update NAV");
            System.out.println("3. Delete Fund");
            System.out.println("4. Search Fund");
            System.out.println("5. View All Funds");
            System.out.println("0. Back");

            int choice = sc.nextInt();

            switch(choice){

                case 1:
                    mutualFundService.addFund(categoryChoice);
                    break;

                case 2:
                    System.out.println("Please enter the fund id to update: ");
                    String fundId=sc.next();
                    System.out.println("Please enter the NAV(net asset value) to update: ");
                    double newNav=sc.nextDouble();
                    System.out.println("Please enter your Admin id: ");
                    String adminId=sc.next();
                    mutualFundService.updateNAV(fundId,newNav,adminId);
                    break;

                case 3:
                    mutualFundService.deleteFund(categoryChoice);
                    break;

                case 4:
                    mutualFundService.searchFunds(categoryChoice);
                    break;

                case 5:
                    mutualFundService.displayFunds(categoryChoice);
                    break;

                case 0:
                    return;

                default:
                    System.out.println("Invalid Choice");
            }

        }

    }





}