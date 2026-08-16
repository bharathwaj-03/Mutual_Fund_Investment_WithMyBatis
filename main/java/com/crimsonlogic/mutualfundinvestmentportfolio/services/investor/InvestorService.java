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



    private final UserDBService userDBService =
            new UserDBService();

    private final NomineeDBService nomineeDBService =
            new NomineeDBService();
    private final InvestorDBService investorDBService =
            new InvestorDBService();

    private final PortfolioService portfolioService;

    private final InvestmentService investmentService;



  Scanner sc =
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

    }

    // ==================== Uses String Validation Functional Interface====================
    public UserDataValidation nameValidate = (String str) -> {
        // Name must not be empty or blank
        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException("Please enter a valid name.");
        }

        // Name must contain only alphabets and spaces
        boolean isValid = str.matches("^[a-zA-Z]+(?: [a-zA-Z]+)*$");

        if (!isValid) {
            throw new UserDataValidationException(
                    "Please enter a valid name. Name should contain only alphabets and spaces."
            );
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
            throw new UserDataValidationException("Please enter a valid PAN (5 letters IN CAPS followed by 4 digits and one LETTER).");
        }
        return str;
    };
    public UserDataValidation genderValidate = (String str) -> {

        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException(
                    "Please enter gender."
            );
        }

        boolean isValid = str.matches("(?i)^(male|female)$");

        if (!isValid) {
            throw new UserDataValidationException(
                    "Gender must be Male or Female."
            );
        }

        return str.toUpperCase();
    };


    public UserDataValidation ageValidate = (String str) -> {

        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException(
                    "Please enter age."
            );
        }

        try {
            int age = Integer.parseInt(str);

            if (age <= 0) {
                throw new UserDataValidationException(
                        "Age must be greater than 0."
                );
            }

            return str;

        } catch (NumberFormatException e) {
            throw new UserDataValidationException(
                    "Age must contain only numbers."
            );
        }
    };
    public UserDataValidation passwordValidate = (String str) -> {

        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException(
                    "Password cannot be empty."
            );
        }

        boolean isValid = str.matches(
                "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^a-zA-Z0-9]).{6,}$"
        );

        if (!isValid) {
            throw new UserDataValidationException(
                    "Password must contain at least 6 characters, " +
                            "one uppercase letter, one lowercase letter, " +
                            "one digit and one special character."
            );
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


        // 2. Create Password
        while (true) {
            try {
                System.out.print("Create Password : ");

                String password = sc.next();

                passwordValidate.validate(password);

                investor.setPassword(password);

                break;

            } catch (UserDataValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


        // 3. Enter Email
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


        // 4. Enter Phone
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


        // 5. Enter PAN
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


        // =====================================================
        // NOMINEE DETAILS
        // =====================================================

        System.out.println("\n===== NOMINEE DETAILS =====");

        Nominee nominee = new Nominee();

        nominee.setNomineeId(
                IdGeneratorUtil.generateNomineeId()
        );


        // 1. Nominee Name
        while (true) {
            try {
                System.out.print("Enter Nominee Name : ");

                String nomineeNameInput = sc.next();

                String nomineeName =
                        nameValidate.validate(nomineeNameInput);

                nominee.setName(nomineeName);

                break;

            } catch (UserDataValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


        // 2. Nominee Age
        while (true) {
            try {
                System.out.print("Enter Nominee Age : ");

                String ageInput = sc.next();

                String validAge =
                        ageValidate.validate(ageInput);

                nominee.setAge(Integer.parseInt(validAge));

                break;

            } catch (UserDataValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


        // 3. Nominee Gender
        while (true) {
            try {
                System.out.print("Enter Nominee Gender : ");

                String genderInput = sc.next();

                String gender =
                        genderValidate.validate(genderInput);

                nominee.setGender(gender);

                break;

            } catch (UserDataValidationException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }


        // 4. Relationship
        System.out.print("Enter Relationship with Nominee : ");

        nominee.setRelationship(
                sc.next()
        );


        investor.setNominee(nominee);


        // =====================================================
        // PASSWORD HASHING
        // =====================================================

        investor.setPassword(
                PasswordUtil.hashPassword(
                        investor.getPassword()
                )
        );


        // =====================================================
        // DATABASE INSERT
        // =====================================================

        // 1. Insert nominee FIRST
        nomineeDBService.insertNominee(nominee);

        // 2. Insert parent user
        userDBService.insertUser(investor);

        // 3. Insert investor child row
        investorDBService.insertInvestor(investor);


        // =====================================================
        // SUCCESS MESSAGE
        // =====================================================

        System.out.println("\n======================================");
        System.out.println("     INVESTOR REGISTRATION SUCCESS");
        System.out.println("======================================");

        System.out.println("Investor ID : " + investor.getUserId());
        System.out.println("Name        : " + investor.getName());
        System.out.println("Email       : " + investor.getEmail());
        System.out.println("Phone       : " + investor.getPhoneNumber());

        System.out.println("\nPortfolio is being created...");

        portfolioService.createPortfolio(
                investor.getUserId()
        );

        System.out.println(
                "\nRegistration completed successfully!"
        );

        investmentService.startInvestment(investor);
    }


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

        System.out.print("\nEnter Investor ID : ");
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
                investorDBService.getAllInvestors();

        if (investors == null || investors.isEmpty()) {

            System.out.println("\nNo Investors Found.");
            return;
        }

        System.out.println("\n==============================================================");
        System.out.println("                    ALL INVESTORS");
        System.out.println("==============================================================");

        for (Investor investor : investors) {

            System.out.println("----------------------------------------------");

            System.out.println("Investor ID       : "
                    + investor.getUserId());

            System.out.println("Name              : "
                    + investor.getName());

            System.out.println("Email             : "
                    + investor.getEmail());

            System.out.println("Phone Number      : "
                    + investor.getPhoneNumber());

            System.out.println("PAN Number        : "
                    + investor.getPanNumber());

            System.out.println("Registration Date : "
                    + investor.getRegistrationDate());

            System.out.println("Risk Profile      : "
                    + investor.getRiskProfile());

            System.out.println("Active            : "
                    + investor.isActive());

            if (investor.getNominee() != null) {

                System.out.println("\nNominee Details");
                System.out.println("Nominee ID        : "
                        + investor.getNominee().getNomineeId());

                System.out.println("Nominee Name      : "
                        + investor.getNominee().getName());

                System.out.println("Nominee Age       : "
                        + investor.getNominee().getAge());

                System.out.println("Nominee Gender    : "
                        + investor.getNominee().getGender());

                System.out.println("Relationship      : "
                        + investor.getNominee().getRelationship());

            } else {

                System.out.println("\nNominee Details   : Not Available");
            }
        }

        System.out.println("==============================================================");
    }


}