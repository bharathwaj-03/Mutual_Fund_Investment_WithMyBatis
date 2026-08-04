package com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.MutualFundNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.MutualFundDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.DebtFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.EquityFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.HybridFund;

import java.util.*;

import static com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil.generateFundId;

public class MutualFundService {

    private final MutualFundDBService mutualFundDBService =
            new MutualFundDBService();

    private final Map<String, MutualFund> fundsMap =
            new LinkedHashMap<>();

    public final Map<String, Integer> debtSchemes =
            new LinkedHashMap<>();

    public final Map<String, Integer> equitySchemes =
            new LinkedHashMap<>();


    public final Map<String, Integer> hybridSchemes =
            new LinkedHashMap<>();

    private final Scanner sc = new Scanner(System.in);

    public MutualFundService() {

//        debtSchemes.put("SBI Debt Income Fund", 250);
//        debtSchemes.put("ICICI Corporate Bond Fund", 300);
//        debtSchemes.put("HDFC Government Securities Fund", 300);
//
//        equitySchemes.put("SBI Bluechip Fund", 500);
//        equitySchemes.put("ICICI Equity Fund", 600);
//        equitySchemes.put("HDFC Top 100 Fund", 700);
//
//        hybridSchemes.put("SBI Hybrid Fund", 400);
//        hybridSchemes.put("ICICI Balanced Advantage", 450);
//        hybridSchemes.put("HDFC Hybrid Equity", 500);
    }



    /**
     * Called from InvestmentService
     *
     * Returns the MutualFund selected by the investor.
     */
    public MutualFund chooseMutualFund(String recommendedCategory) {

        System.out.println("\n=================================");
        System.out.println(" MUTUAL FUND SELECTION ");
        System.out.println("=================================");

        String selectedCategory =
                chooseCategory(recommendedCategory);

        MutualFund mutualFund = null;

        switch (selectedCategory) {

            case "Debt Fund":
                mutualFund = createDebtFund();
                break;

            case "Equity Fund":
                mutualFund = createEquityFund();
                break;

            case "Hybrid Fund":
                mutualFund = createHybridFund();
                break;

            default:
                System.out.println("Invalid Category.");
                return null;
        }

        if (mutualFund != null) {

            mutualFundDBService.insertFund(
                    mutualFund);

            System.out.println("\nFund Selected Successfully");

            System.out.println(fundsMap);
        }

        return mutualFund;
    }

    /**
     * Display Recommendation
     * Let investor choose category.
     */
    private String chooseCategory(String recommendedCategory) {

        while (true) {

            System.out.println("\nRecommended Fund Category : "
                    + recommendedCategory);

            System.out.println("\nChoose Fund Category");

            System.out.println("1. Equity Fund");

            System.out.println("2. Debt Fund");

            System.out.println("3. Hybrid Fund");

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    return "Equity Fund";

                case 2:
                    return "Debt Fund";

                case 3:
                    return "Hybrid Fund";

                default:
                    System.out.println("Invalid Choice. Try Again.");
            }
        }
    }

    /*
        Implement in Part-2
     */
    private DebtFund createDebtFund() {

        DebtFund debtFund = new DebtFund();

        List<MutualFund> funds =
                mutualFundDBService.getFundsByCategory(
                        "Debt Fund");

        System.out.println("\n===== DEBT FUNDS =====");

        for(int i=0;i<funds.size();i++){

            MutualFund fund =
                    funds.get(i);

            System.out.println(
                    (i+1)+". "
                            +fund.getFundName()
                            +" (Minimum Investment ₹"
                            +fund.getMinimumInvestment()
                            +")");
        }

        System.out.print("Choose Fund : ");

        int choice = sc.nextInt();

        while (choice < 1 || choice > funds.size()) {

            System.out.println("Invalid Choice.");

            System.out.print("Enter Again : ");

            choice = sc.nextInt();
        }

        DebtFund selectedFund =
                (DebtFund) funds.get(choice-1);

      //  debtFund.setFundId(generateFundId());
//
//        debtFund.setFundName(selectedFund);
//
//        debtFund.setFundHouse(selectedFund.split("\\s+")[0]+"Mutual Fund");
//
//        debtFund.setFundCategory("Debt Fund");
//
//        debtFund.setMinimumInvestment(
//                debtSchemes.get(selectedFund));
//
//        debtFund.setNav(
//                debtSchemes.get(selectedFund));
//
//        debtFund.setRiskLevel("Low");
//
//        System.out.println("\nSelected Fund");
//
//        System.out.println("Fund Name: "+debtFund.getFundName()+" Fund Category: "+debtFund.getFundCategory()+  "Fund House: "+debtFund.getFundHouse()+ " (Minumum Investement/NAV): "+debtFund.getMinimumInvestment());

        return selectedFund;
    }

    private EquityFund createEquityFund() {

        EquityFund equityFund = new EquityFund();

    List<MutualFund> funds=    mutualFundDBService
                .getFundsByCategory(
                        "Equity Fund");

     //   List<String> fundNames =
        //        new ArrayList<>(equitySchemes.keySet());



        System.out.println("\n===== EQUITY FUNDS =====");

        for (int i = 0; i < funds.size(); i++) {

           MutualFund fund = funds.get(i);

            System.out.println(
                    (i + 1) + ". "
                            + fund.getFundName()
                            + " (Minimum Investment ₹"
                            + fund.getMinimumInvestment()
                            + ")");
        }
        System.out.print("Choose Fund : ");

        int choice = sc.nextInt();

        while (choice < 1 || choice > funds.size()) {

            System.out.println("Invalid Choice.");

            System.out.print("Enter Again : ");

            choice = sc.nextInt();
        }

        EquityFund selectedFund =
                (EquityFund) funds.get(choice - 1);

//        equityFund.setFundCategory("Equity Fund");
//
//        equityFund.setFundName(selectedFund);
//
//        equityFund.setFundHouse(selectedFund.split("\\s+")[0]+"Mutual Fund");
//
//        equityFund.setMinimumInvestment(
//                equitySchemes.get(selectedFund));
//
//        equityFund.setNav(
//                equitySchemes.get(selectedFund));
//
//        equityFund.setRiskLevel("High");
//
//        equityFund.setFundId(generateFundId());
//
//        System.out.println("\nSelected Fund");
//
//        System.out.println("Fund Name: "+equityFund.getFundName()+" Fund Category: "+equityFund.getFundCategory()+ "Fund House: "+equityFund.getFundHouse()+ " Minumum Investement: "+equityFund.getMinimumInvestment());


        return selectedFund;
    }

    private HybridFund createHybridFund() {

        HybridFund hybridFund = new HybridFund();

//        List<String> fundNames =
//                new ArrayList<>(hybridSchemes.keySet());

        List<MutualFund> funds=    mutualFundDBService
                .getFundsByCategory(
                        "Hybrid Fund");




        System.out.println("\n===== HYBRID FUNDS =====");

        for (int i = 0; i < funds.size(); i++) {

            MutualFund fund = funds.get(i);

            System.out.println(
                    (i + 1) + ". "
                            + fund.getFundName()
                            + " (Minimum Investment ₹"
                            + fund.getMinimumInvestment()
                            + ")");
        }

        System.out.print("Choose Fund : ");

        int choice = sc.nextInt();

        while (choice < 1 || choice > funds.size()) {

            System.out.println("Invalid Choice.");

            System.out.print("Enter Again : ");

            choice = sc.nextInt();
        }

        HybridFund selectedFund =
                (HybridFund) funds.get(choice - 1);


        return selectedFund;
    }

    /*
        CRUD Operations
        We'll complete in Part-3
     */

    // ========================
// ADD FUND
// ========================

//    public void addFund(int category){
//
////        Map<String,Integer> schemes =
////                getSchemeMap(category);
////
////        System.out.print("Enter Fund Name : ");
////        String name = sc.nextLine();
////
////        System.out.print("Minimum Investment : ");
////        int amount = sc.nextInt();
//        MutualFund fund =
//                new DebtFund(); // or based on category
//
//        fund.setFundId(
//                generateFundId());
//
//        fund.setFundName(name);
//
//        fund.setMinimumInvestment(amount);
//
//...
//
//        mutualFundDBService
//                .insertFund(fund);
//
//        schemes.put(name,amount);
//
//        System.out.println("Fund Added Successfully.");
//    }

    public void updateFund(int category){

        System.out.print("Enter Fund Name : ");
        sc.nextLine();
        String fundName = sc.nextLine();

        MutualFund fund =
                mutualFundDBService.getFundByName(fundName);

        if (fund == null) {
            System.out.println("Fund not found.");
            return;
        }

        System.out.print("Enter New Minimum Investment : ");
        double amount = sc.nextDouble();

        fund.setMinimumInvestment(amount);
        fund.setNav(amount);

        mutualFundDBService.updateFund(fund);

        System.out.println("Fund Updated Successfully.");



    }
    public void deleteFund(int category){

        System.out.print("Enter Fund Name : ");
        sc.nextLine();
        String fundName = sc.nextLine();

        MutualFund fund =
                mutualFundDBService.getFundByName(fundName);

        if (fund == null) {
            System.out.println("Fund not found.");
            return;
        }

        mutualFundDBService.deleteFund(fund.getFundId());

        System.out.println("Fund Deleted Successfully.");

    }
    public void displayFunds(int category){
        String categoryName = switch (category) {
            case 1 -> "Debt Fund";
            case 2 -> "Equity Fund";
            case 3 -> "Hybrid Fund";
            default -> "";
        };

        mutualFundDBService
                .getFundsByCategory(categoryName)
                .forEach(System.out::println);
    }
    public void searchFunds(int category){
        System.out.print("Enter Fund Name : ");
        sc.nextLine();
        String fundName = sc.nextLine();

        MutualFund fund =
                mutualFundDBService.getFundByName(fundName);

        if (fund == null) {
            System.out.println("Fund not found.");
            return;
        }

        System.out.println(fund);

    }

    // ========================
// SEARCH FUND
// ========================

    public MutualFund searchFund(String fundName) {

        if (!fundsMap.containsKey(fundName)) {

            System.out.println("Fund Not Found.");

            return null;
        }

        return mutualFundDBService.getFundByName(fundName);
    }

    // ========================
// DELETE FUND
// ========================

    public void deleteFund() {

        System.out.print("Enter Fund Name : ");
        sc.nextLine();
        String fundName = sc.nextLine();

        MutualFund fund =
                mutualFundDBService.getFundByName(fundName);

        if (fund == null) {
            System.out.println("Fund Not Found.");
            return;
        }

        mutualFundDBService.deleteFund(fund.getFundId());

        System.out.println("Fund Deleted Successfully.");

    }
    public void viewAllFunds() {
        mutualFundDBService
                .getAllFunds()
                .forEach(System.out::println);
    }

    public int getCurrentNav(
            String category,
            String fundName) throws MutualFundNotFoundException {

        MutualFund fund =
                mutualFundDBService
                        .getFundByName(fundName);

        if (fund == null) {
            throw new MutualFundNotFoundException("Fund Not Found");
        }

        return (int) fund.getNav();
    }
 //   public Map<String, MutualFund> getFundsMap() {
//        return fundsMap;
//    }
 public List<MutualFund> getAllFunds() {
     return mutualFundDBService.getAllFunds();
 }


}