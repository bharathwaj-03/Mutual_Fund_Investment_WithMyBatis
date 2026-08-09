package com.crimsonlogic.mutualfundinvestmentportfolio.services.investor;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InvestorNotFoundException;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.UserDataValidationException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.InvestorMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.UserMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Investment;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces.UserDataValidation;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investment.InvestmentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.User;
import org.apache.ibatis.session.SqlSession;
//import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.ScannerUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.InvestorDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.UserDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.security.PasswordUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.NomineeDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Nominee;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;



public class InvestorService {

//    private final Map<String, Investor> investorMap =
//            new HashMap<>();

    private final UserDBService userDBService =
            new UserDBService();

    private final NomineeDBService nomineeDBService =
            new NomineeDBService();
    private final InvestorDBService investorDBService =
            new InvestorDBService();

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
    public UserDataValidation nameValidate = (String str) -> {
        //  Name must not be empty or blank
        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException("Please enter a valid name.");
        }
        return str.toUpperCase();
    };

    public UserDataValidation emailValid = (String str) -> {
        boolean isValid = str.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$");
        if (!isValid) {
            throw new UserDataValidationException("Please enter a valid email address. Ex:  name@company.com");
        }
        return str;
    };

    public UserDataValidation phoneNum = (String str) -> {
        boolean isValid = str.matches("^[6-9]\\d{9}$");
        if (!isValid) {
            throw new UserDataValidationException("Please enter a valid 10-digit phone number.");
        }
        return str;
    };

    public UserDataValidation panValidate = (String str) -> {
        boolean isValid = str.matches("^[A-Z]{5}[0-9]{4}[A-Z]{1}$");
        if (!isValid) {
            throw new UserDataValidationException("Please enter a valid PAN (5 letters IN CAPS followed by 5 digits).");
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
            } catch (UserDataValidationException e) {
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
            } catch (UserDataValidationException e) {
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
            } catch (UserDataValidationException e) {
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
            } catch (UserDataValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        investor.setRegistrationDate(dateUtil.getCurrentDate());
        investor.setActive(true);
        investor.setUserRole("INVESTOR");

        System.out.println("\n===== NOMINEE DETAILS =====");

        Nominee nominee = new Nominee();

        nominee.setNomineeId(
                IdGeneratorUtil.generateNomineeId()
        );

        System.out.print("Enter Nominee Name : ");

        nominee.setName(
                sc.next().toUpperCase()
        );

        System.out.print("Enter Nominee Age : ");

        int nomineeAge = sc.nextInt();

        if (nomineeAge <= 0) {

            System.out.println("Invalid nominee age.");
            return;
        }

        nominee.setAge(nomineeAge);

        System.out.print("Enter Nominee Gender : ");
        nominee.setGender(sc.next());

        System.out.print("Enter Relationship with Nominee : ");
        nominee.setRelationship(sc.next());

        investor.setNominee(nominee);


//        investorMap.put(investor.getUserId(), investor);
        investor.setPassword(
                PasswordUtil.hashPassword(
                        investor.getPassword()));

        // 1. Insert nominee FIRST
        nomineeDBService.insertNominee(nominee);

// 2. Insert parent userN
        userDBService.insertUser(investor);

// 3. Insert investor child row
        investorDBService.insertInvestor(investor);

        System.out.println("\n======================================");
        System.out.println("     INVESTOR REGISTRATION SUCCESS");
        System.out.println("======================================");

        System.out.println("Investor ID : " + investor.getUserId());
        System.out.println("Name        : " + investor.getName());
        System.out.println("Email       : " + investor.getEmail());
        System.out.println("Phone       : " + investor.getPhoneNumber());

        System.out.println("\nPortfolio is being created...");

        portfolioService.createPortfolio(investor.getUserId());

        System.out.println("\nRegistration completed successfully!");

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
            String investorId) {

        return investorDBService.getInvestorByUserId(
                investorId);
    }

    public Investor authenticateInvestor(String userId, String password) {

        Investor investor =
                investorDBService.getInvestorByUserId(userId);

        if (investor == null) {
            System.out.println("Investor not found.");
            return null;
        }

        if (!PasswordUtil.verifyPassword(
                password,
                investor.getPassword())) {

            System.out.println("Incorrect Password.");
            return null;
        }

        System.out.println("\nWelcome " + investor.getName());

        return investor;
    }

    public void updateInvestor(
            String userId,
            String email,
            String phone){

        Investor investor =
                investorDBService
                        .getInvestorByUserId(
                                userId);

        if(investor == null){

            System.out.println("Investor Not Found.");

            return;
        }

        investor.setEmail(email);

        investor.setPhoneNumber(phone);

        investorDBService
                .updateInvestor(investor);

        System.out.println(
                "Investor Updated Successfully.");
    }
    public Investor existingInvestor() {

        System.out.print("\nEnter User ID : ");
        String userId = sc.next();

        System.out.print("Enter Password : ");
        String password = sc.next();

        Investor investor =
                authenticateInvestor(
                        userId,
                        password);

        // Correct password
        if (investor != null) {
            return investor;
        }

        // Wrong password
        System.out.println("\nIncorrect Password.");

        System.out.println("\n1. Try Again");
        System.out.println("2. Forgot Password");
        System.out.print("Choice : ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1 -> {
                return existingInvestor();
            }

            case 2 -> {

                boolean changed =
                        resetPassword(userId);

                if (changed) {
                    System.out.println(
                            "\nPassword changed successfully.");
                }

                return null;
            }

            default -> {
                System.out.println("Invalid Choice.");
                return null;
            }
        }
    }

    public boolean resetPassword(String userId) {

        Investor investor =
                investorDBService.getInvestorByUserId(userId);

        if (investor == null) {

            System.out.println(
                    "Investor ID not found.");

            return false;
        }

        while (true) {

            System.out.print(
                    "Enter New Password : ");

            String newPassword = sc.next();

            if (newPassword.length() < 6) {

                System.out.println(
                        "Password should contain minimum 6 characters.");

                continue;
            }

            System.out.print(
                    "Confirm New Password : ");

            String confirmPassword = sc.next();

            if (!newPassword.equals(confirmPassword)) {

                System.out.println(
                        "Passwords do not match. Try again.");

                continue;
            }

            // Hash before saving
            String hashedPassword =
                    PasswordUtil.hashPassword(newPassword);

            investor.setPassword(hashedPassword);

            investorDBService.updateInvestorPassword(
                    investor);

            return true;
        }
    }

    public void deleteInvestor(
            String userId){

        investorDBService
                .deleteInvestor(userId);

        System.out.println(
                "Investor Deleted Successfully.");
    }

    public void viewAllInvestors() {

        List<Investor> investors =
                investorDBService
                        .getAllInvestors();

        if(investors.isEmpty()){

            System.out.println(
                    "No Investors Found.");

            return;
        }

        investors.forEach(
                System.out::println);
    }


}