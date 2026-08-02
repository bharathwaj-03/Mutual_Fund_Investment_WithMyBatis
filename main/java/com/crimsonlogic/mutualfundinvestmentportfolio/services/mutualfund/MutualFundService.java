package com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.MutualFundNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.DebtFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.EquityFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.HybridFund;

import java.util.*;

import static com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil.generateFundId;

public class MutualFundService {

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

        debtSchemes.put("SBI Debt Income Fund", 250);
        debtSchemes.put("ICICI Corporate Bond Fund", 300);
        debtSchemes.put("HDFC Government Securities Fund", 300);

        equitySchemes.put("SBI Bluechip Fund", 500);
        equitySchemes.put("ICICI Equity Fund", 600);
        equitySchemes.put("HDFC Top 100 Fund", 700);

        hybridSchemes.put("SBI Hybrid Fund", 400);
        hybridSchemes.put("ICICI Balanced Advantage", 450);
        hybridSchemes.put("HDFC Hybrid Equity", 500);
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

            fundsMap.put(
                    mutualFund.getFundName(),
                    mutualFund
            );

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

        List<String> fundNames =
                new ArrayList<>(debtSchemes.keySet());

        System.out.println("\n===== DEBT FUNDS =====");

        for (int i = 0; i < fundNames.size(); i++) {

            String name = fundNames.get(i);

            System.out.println((i + 1) + ". "
                    + name
                    + " (Minimum Investment $"
                    + debtSchemes.get(name)
                    + ")");
        }

        System.out.print("Choose Fund : ");

        int choice = sc.nextInt();

        while (choice < 1 || choice > fundNames.size()) {

            System.out.println("Invalid Choice.");

            System.out.print("Enter Again : ");

            choice = sc.nextInt();
        }

        String selectedFund = fundNames.get(choice - 1);

        debtFund.setFundId(generateFundId());

        debtFund.setFundName(selectedFund);

        debtFund.setFundHouse(selectedFund.split("\\s+")[0]+"Mutual Fund");

        debtFund.setFundCategory("Debt Fund");

        debtFund.setMinimumInvestment(
                debtSchemes.get(selectedFund));

        debtFund.setNav(
                debtSchemes.get(selectedFund));

        debtFund.setRiskLevel("Low");

        System.out.println("\nSelected Fund");

        System.out.println("Fund Name: "+debtFund.getFundName()+" Fund Category: "+debtFund.getFundCategory()+  "Fund House: "+debtFund.getFundHouse()+ " (Minumum Investement/NAV): "+debtFund.getMinimumInvestment());

        return debtFund;
    }

    private EquityFund createEquityFund() {

        EquityFund equityFund = new EquityFund();

        List<String> fundNames =
                new ArrayList<>(equitySchemes.keySet());



        System.out.println("\n===== EQUITY FUNDS =====");

        for (int i = 0; i < fundNames.size(); i++) {

            String name = fundNames.get(i);

            System.out.println((i + 1) + ". "
                    + name
                    + " (Minimum Investment $"
                    + equitySchemes.get(name)
                    + ")");
        }
        System.out.print("Choose Fund : ");

        int choice = sc.nextInt();

        while (choice < 1 || choice > fundNames.size()) {

            System.out.println("Invalid Choice.");

            System.out.print("Enter Again : ");

            choice = sc.nextInt();
        }

        String selectedFund =
                fundNames.get(choice - 1);

        equityFund.setFundCategory("Equity Fund");

        equityFund.setFundName(selectedFund);

        equityFund.setFundHouse(selectedFund.split("\\s+")[0]+"Mutual Fund");

        equityFund.setMinimumInvestment(
                equitySchemes.get(selectedFund));

        equityFund.setNav(
                equitySchemes.get(selectedFund));

        equityFund.setRiskLevel("High");

        equityFund.setFundId(generateFundId());

        System.out.println("\nSelected Fund");

        System.out.println("Fund Name: "+equityFund.getFundName()+" Fund Category: "+equityFund.getFundCategory()+ "Fund House: "+equityFund.getFundHouse()+ " Minumum Investement: "+equityFund.getMinimumInvestment());


        return equityFund;
    }

    private HybridFund createHybridFund() {

        HybridFund hybridFund = new HybridFund();

        List<String> fundNames =
                new ArrayList<>(hybridSchemes.keySet());




        System.out.println("\n===== HYBRID FUNDS =====");

        for (int i = 0; i < fundNames.size(); i++) {

            String name = fundNames.get(i);

            System.out.println((i + 1) + ". "
                    + name
                    + " (Minimum Investment $"
                    + hybridSchemes.get(name)
                    + ")");
        }

        System.out.print("Choose Fund : ");

        int choice = sc.nextInt();

        while (choice < 1 || choice > fundNames.size()) {

            System.out.println("Invalid Choice.");

            System.out.print("Enter Again : ");

            choice = sc.nextInt();
        }

        String selectedFund =
                fundNames.get(choice - 1);

        hybridFund.setFundCategory("Hybrid Fund");

        hybridFund.setFundName(selectedFund);

        hybridFund.setFundHouse(selectedFund.split("\\s+")[0]+"Mutual Fund");

        hybridFund.setMinimumInvestment(
                hybridSchemes.get(selectedFund));

        hybridFund.setNav(
                hybridSchemes.get(selectedFund));

        hybridFund.setRiskLevel("Medium");

        hybridFund.setFundId(generateFundId());

        System.out.println("\nSelected Fund");

        System.out.println("Fund Name: "+hybridFund.getFundName()+" Fund Category:  "+hybridFund.getFundCategory()+ "Fund House: "+hybridFund.getFundHouse()+ " Minumum Investement: "+hybridFund.getMinimumInvestment());

        return hybridFund;
    }

    /*
        CRUD Operations
        We'll complete in Part-3
     */

    // ========================
// ADD FUND
// ========================

    public void addFund(int category){

        Map<String,Integer> schemes =
                getSchemeMap(category);

        System.out.print("Enter Fund Name : ");
        String name = sc.nextLine();

        System.out.print("Minimum Investment : ");
        int amount = sc.nextInt();

        schemes.put(name,amount);

        System.out.println("Fund Added Successfully.");
    }

    public void updateFund(int category){

        Map<String,Integer> schemes =
                getSchemeMap(category);

        System.out.print("Enter Fund Name you want to update: ");


        String fund = sc.nextLine();

        try{
            if(schemes.containsKey(fund)){
                System.out.print("Minimum Investment : ");
                int amount = sc.nextInt();
                schemes.put(fund,amount);
                System.out.println("Fund Updated Successfully.");

            }else{
                throw new MutualFundNotFoundException("Entered fund is not available , please enter current fund name");
            }
        } catch(Exception e){
            System.out.println(e.getMessage());
        }







    }
    public void deleteFund(int category){

        Map<String,Integer> schemes =
                getSchemeMap(category);

        System.out.print("Enter Fund Name : ");

        sc.nextLine();

        String name = sc.nextLine();

        if(schemes.remove(name)!=null){

            System.out.println("Deleted Successfully.");

        }else{

            System.out.println("Fund Not Found.");

        }

    }
    public void displayFunds(int category){
        Map<String,Integer> schemes =
                getSchemeMap(category);
        schemes.forEach(
                (name,amount)->
                        System.out.println(name+" ₹"+amount)
        );
    }
    public void searchFunds(int category){
        Map<String,Integer> schemes =
                getSchemeMap(category);

        System.out.print("Enter Fund Name you want to search: ");


        String fund = sc.nextLine();

        try{
            if(schemes.containsKey(fund)){
                System.out.println("Minium Net value for the fund: ");
                System.out.print(schemes.get(fund));


            }else{
                throw new MutualFundNotFoundException("Entered fund is not available , please enter current fund name");
            }
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

    }
    private Map<String,Integer> getSchemeMap(int category){

        switch(category){

            case 1:
                return debtSchemes;

            case 2:
                return equitySchemes;

            case 3:
                return hybridSchemes;

            default:
                return null;
        }

    }
    // ========================
// SEARCH FUND
// ========================

    public MutualFund searchFund(String fundName) {

        if (!fundsMap.containsKey(fundName)) {

            System.out.println("Fund Not Found.");

            return null;
        }

        return fundsMap.get(fundName);
    }

    // ========================
// DELETE FUND
// ========================

    public void deleteFund() {

        System.out.print("Enter Fund Name : ");

        sc.nextLine();

        String fundName = sc.nextLine();

        if (fundsMap.remove(fundName) != null) {

            System.out.println("Fund Deleted Successfully.");
        }

        else {

            System.out.println("Fund Not Found.");
        }

    }
    public void viewAllFunds() {

        System.out.println("\n========== ALL MUTUAL FUNDS ==========");

        System.out.println("\n----- DEBT FUNDS -----");

        if (debtSchemes.isEmpty()) {

            System.out.println("No Debt Funds Available.");

        } else {

            debtSchemes.forEach((name, amount) ->
                    System.out.println(name +
                            " (Minimum Investment $" + amount + ")"));
        }

        System.out.println("\n----- EQUITY FUNDS -----");

        if (equitySchemes.isEmpty()) {

            System.out.println("No Equity Funds Available.");

        } else {

            equitySchemes.forEach((name, amount) ->
                    System.out.println(name +
                            " (Minimum Investment $" + amount + ")"));
        }

        System.out.println("\n----- HYBRID FUNDS -----");

        if (hybridSchemes.isEmpty()) {

            System.out.println("No Hybrid Funds Available.");

        } else {

            hybridSchemes.forEach((name, amount) ->
                    System.out.println(name +
                            " (Minimum Investment $" + amount + ")"));
        }
    }

    public int getCurrentNav(String category,
                             String fundName) {

        Map<String,Integer> schemes = switch (category) {

            case "Debt Fund" -> debtSchemes;

            case "Equity Fund" -> equitySchemes;

            case "Hybrid Fund" -> hybridSchemes;

            default -> null;
        };
        try{
            if(schemes == null || !schemes.containsKey(fundName)){

                throw new MutualFundNotFoundException(
                        "Fund not found");
            }
        } catch (Exception e){
            System.out.println(e.getMessage());
        }



        return schemes.get(fundName);
    }
    public Map<String, MutualFund> getFundsMap() {
        return fundsMap;
    }
    public List<MutualFund> getAllFunds() {

        List<MutualFund> funds = new ArrayList<>();

        debtSchemes.forEach((name, nav) -> {

            DebtFund fund = new DebtFund();
            fund.setFundName(name);
            fund.setFundCategory("Debt Fund");
            fund.setNav(nav);
            fund.setRiskLevel("Low");

            funds.add(fund);
        });

        equitySchemes.forEach((name, nav) -> {

            EquityFund fund = new EquityFund();
            fund.setFundName(name);
            fund.setFundCategory("Equity Fund");
            fund.setNav(nav);
            fund.setRiskLevel("High");

            funds.add(fund);
        });

        hybridSchemes.forEach((name, nav) -> {

            HybridFund fund = new HybridFund();
            fund.setFundName(name);
            fund.setFundCategory("Hybrid Fund");
            fund.setNav(nav);
            fund.setRiskLevel("Medium");

            funds.add(fund);
        });

        return funds;
    }


}