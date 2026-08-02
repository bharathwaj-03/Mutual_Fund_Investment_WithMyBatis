package com.crimsonlogic.mutualfundinvestmentportfolio.services.investor;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InvestorNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.StringValidationException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.InvestorMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.UserMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Investment;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces.StringValidation;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investment.InvestmentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.User;
import org.apache.ibatis.session.SqlSession;
//import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.ScannerUtil;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;



public class InvestorService {

    private final Map<String, Investor> investorMap =
            new HashMap<>();

    private final PortfolioService portfolioService;

    private final InvestmentService investmentService;

    //  private final Investment investment;

    private final Scanner sc =
            new Scanner(System.in);

    private final IdGeneratorUtil idGeneratorUtil =
            new IdGeneratorUtil();

    private final DateUtil dateUtil =
            new DateUtil();

    public InvestorService(
            PortfolioService portfolioService,
            InvestmentService investmentService
    ) {

        this.portfolioService = portfolioService;
        this.investmentService = investmentService;
        //   this.investment=investment;
    }

    // ==================== Uses String Validation Functional Interface====================
    public StringValidation nameValidate = (String str) -> {
        //  Name must not be empty or blank
        if (str == null || str.trim().isEmpty()) {
            throw new StringValidationException("Please enter a valid name.");
        }
        return str.toUpperCase();
    };

    public StringValidation emailValid = (String str) -> {
        boolean isValid = str.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
        if (!isValid) {
            throw new StringValidationException("Please enter a valid email address. Ex:  name@company.com");
        }
        return str;
    };

    public StringValidation phoneNum = (String str) -> {
        boolean isValid = str.matches("^\\d{10}$");
        if (!isValid) {
            throw new StringValidationException("Please enter a valid 10-digit phone number.");
        }
        return str;
    };

    public StringValidation panValidate = (String str) -> {
        boolean isValid = str.matches("^[A-Z]{5}[0-9]{5}$");
        if (!isValid) {
            throw new StringValidationException("Please enter a valid PAN (5 letters IN CAPS followed by 5 digits).");
        }
        return str;
    };



    public void registerInvestor() {

        Investor investor = new Investor();

        System.out.println("\n===== INVESTOR REGISTRATION =====");

        investor.setUserId(idGeneratorUtil.generateInvestorId());



        // 1. Enter Name
        while (true) {
            try {
                System.out.print("Enter Name : ");
                String nameInput = sc.nextLine();
                String name = nameValidate.validate(nameInput);
                investor.setName(name);
                break;
            } catch (StringValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        while (true) {

            System.out.print("Create Password : ");

            String password = sc.next();

            if(password.length() >= 6){

                investor.setPassword(password);

                break;
            }

            System.out.println("Password should contain minimum 6 characters.");
        }

        // 2. Enter Email
        while (true) {
            try {
                System.out.print("Enter Email : ");
                String inputEmail = sc.next();
                emailValid.validate(inputEmail);
                investor.setEmail(inputEmail);
                break;
            } catch (StringValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // 3. Enter Phone
        while (true) {
            try {
                System.out.print("Enter Phone : ");
                String ph = sc.next();
                phoneNum.validate(ph);
                investor.setPhoneNumber(ph);
                break;
            } catch (StringValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        // 4. Enter PAN
        while (true) {
            try {
                System.out.print("Enter PAN : ");
                String pan = sc.next();
                panValidate.validate(pan);
                investor.setPanNumber(pan);
                break;
            } catch (StringValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        investor.setRegistrationDate(dateUtil.getCurrentDate());
        investor.setActive(true);
        investor.setUserRole("INVESTOR");

//        investorMap.put(investor.getUserId(), investor);
        try(SqlSession session=
                    DBUtil.getSession()){

            UserMapper userMapper=
                    session.getMapper(UserMapper.class);

            InvestorMapper investorMapper=
                    session.getMapper(InvestorMapper.class);

            userMapper.insertUser(investor);

            investorMapper.insertInvestor(investor);

        }

        System.out.println("\nInvestor Registered Successfully.");
        System.out.println(investor);

        portfolioService.createPortfolio(investor.getUserId());
        investmentService.startInvestment(investor);
    }
    // ==========================
    // EXISTING INVESTOR
    // ==========================

//    public void startExistingInvestor(
//            String investorId) {
//
//        Investor investor =
//                investorMap.get(investorId);
//
//        try{
//            if (investor == null) {
//
//                throw new InvestorNotFoundException("Investor id not found ,please register yourself first");
//            }
//        }catch(Exception e){
//            System.out.println(e.getMessage());
//            return;
//        }
//
//
//
//        System.out.println(
//                "\nWelcome Back "
//                        + investor.getName());
//
//        investmentService.startInvestment(
//                investor);
//    }

    public Investor searchInvestor(
            long investorId) {

        return investorMap.get(investorId);
    }

//    public boolean authenticateInvestor(String userId,
//                                        String password) {
//
//        Investor investor = investorMap.get(userId);
//
//        if(investor == null){
//
//            System.out.println("Investor not found.");
//
//            return false;
//        }
//
//        if(!investor.getPassword().equals(password)){
//
//            System.out.println("Incorrect Password.");
//
//            return false;
//        }
//
//        System.out.println("\nWelcome Back "
//                + investor.getName());
//
//        investmentService.startInvestment(investor);
//
//        return true;
//    }

    public boolean authenticateInvestor(
            String userId,
            String password) {

        try (SqlSession session =
                     DBUtil.getSession()) {

            InvestorMapper investorMapper =
                    session.getMapper(InvestorMapper.class);

            Investor investor =
                    investorMapper.authenticateInvestor(
                            userId,
                            password,"INVESTOR");

            if (investor == null) {

                System.out.println("Invalid User ID or Password.");

                return false;
            }



            System.out.println("\nWelcome Back "
                    + investor.getName());

            investmentService.startInvestment(investor);

            return true;
        }
    }

    public void updateInvestor(
            long investorId,
            String email,
            String phone) {

        Investor investor =
                investorMap.get(investorId);

        if (investor == null) {

            System.out.println("Investor Not Found.");

            return;
        }

        investor.setEmail(email);

        investor.setPhoneNumber(phone);

        System.out.println(
                "Investor Updated Successfully.");
    }

    public void deleteInvestor(
            long investorId) {

        if (investorMap.remove(investorId)
                != null) {

            System.out.println(
                    "Investor Deleted Successfully.");
        }

        else {

            System.out.println(
                    "Investor Not Found.");
        }
    }

    public void viewAllInvestors() {

        if (investorMap.isEmpty()) {

            System.out.println(
                    "No Investors Found.");

            return;
        }

        investorMap.values()
                .forEach(System.out::println);
    }

    public Map<String, Investor> getInvestorMap() {

        return investorMap;
    }
}