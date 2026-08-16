package com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.MutualFundNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.MutualFundDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.DebtFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.EquityFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund.HybridFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.NAVHistoryDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.nav.NAVHistory;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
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
    private final NAVHistoryDBService navHistoryDBService= new NAVHistoryDBService();


    public final Map<String, Integer> hybridSchemes =
            new LinkedHashMap<>();

   Scanner sc = new Scanner(System.in);
    String riskProfile="";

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
                    riskProfile="HIGH";

                    return "Equity Fund";

                case 2:
                    riskProfile="LOW";

                    return "Debt Fund";

                case 3:
                    riskProfile="MEDIUM";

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

    public void addFund(int category) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Fund Name : ");
        String name = sc.nextLine();

        System.out.print("Minimum Investment : ");
        int amount = sc.nextInt();

        System.out.print("Current NAV : ");
        double nav = sc.nextDouble();



        System.out.println();

        MutualFund fund;

        switch (category) {

            case 1:
                fund = new DebtFund();
                fund.setFundCategory("DEBT");
                break;

            case 2:
                fund = new EquityFund();
                fund.setFundCategory("EQUITY");
                break;

            case 3:
                fund = new HybridFund();
                fund.setFundCategory("HYBRID");
                break;

            default:
                System.out.println("Invalid Fund Category.");
                return;
        }

        fund.setFundId(generateFundId());

        fund.setFundName(name);

        fund.setMinimumInvestment(amount);

        fund.setNav(nav);

        mutualFundDBService.insertFund(fund);

        System.out.println("\nFund Added Successfully.");
        System.out.println("--------------------------------");
        System.out.println("Fund ID          : " + fund.getFundId());
        System.out.println("Fund Name        : " + fund.getFundName());
        System.out.println("Category         : " + fund.getFundCategory());
        System.out.println("Minimum Invest.  : " + fund.getMinimumInvestment());
        System.out.println("Current NAV      : " + fund.getNav());
    }

    public void updateNAV(
            String fundId,
            double newNAV,
            String adminId) {

        // 1. Find fund
        MutualFund mutualFund =
                mutualFundDBService.getFundById(fundId);

        if (mutualFund == null) {

            System.out.println("Mutual Fund not found.");
            return;
        }

        // 2. Validate NAV
        if (newNAV <= 0) {

            System.out.println(
                    "NAV must be greater than 0.");

            return;
        }

        // 3. Store old NAV
        double oldNAV =
                mutualFund.getNav();

        // 4. Prevent same NAV
        // 4. Prevent same NAV
        if (oldNAV == newNAV) {

            System.out.println(
                    "New NAV is same as current NAV.");

            return;
        }

        // 5. Update current NAV
        mutualFund.setNav(newNAV);

        mutualFundDBService.updateFund(
                mutualFund);


        // =====================================================
        // 6. Create NAV History
        // =====================================================

        NAVHistory history =
                new NAVHistory();

        history.setHistoryId(
                IdGeneratorUtil.generateNavHistoryId());

        // HAS-A relationship
        history.setMutualFund(
                mutualFund);

        history.setOldNav(oldNAV);

        history.setNewNav(newNAV);

        history.setChangeDate(
                DateUtil.getCurrentDate());

        history.setChangedBy(adminId);


        // 7. Save history
        navHistoryDBService.insertNAVHistory(
                history);


        // =====================================================
        // 8. Display result
        // =====================================================

        System.out.println(
                "\nNAV Updated Successfully.");

        System.out.println("--------------------------------");

        System.out.println(
                "Fund ID   : "
                        + mutualFund.getFundId());

        System.out.println(
                "Fund Name : "
                        + mutualFund.getFundName());

        System.out.println(
                "Old NAV   : ₹"
                        + oldNAV);

        System.out.println(
                "New NAV   : ₹"
                        + newNAV);

        System.out.println(
                "Changed By: "
                        + adminId);

        System.out.println(
                "Date      : "
                        + history.getChangeDate());
    }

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
        int amount = sc.nextInt();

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
        String fundName = sc.next().trim();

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

 public List<MutualFund> getAllFunds() {
     return mutualFundDBService.getAllFunds();
 }


}