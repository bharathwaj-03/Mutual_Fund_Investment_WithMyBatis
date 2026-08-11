package com.crimsonlogic.mutualfundinvestmentportfolio.services.investment;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InvalidDateException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InvalidInvestmentException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.MutualFundNotFoundException;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.UserDataValidationException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.*;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Investment;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction.BuyTransaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction.SIPTransaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces.UserDataValidation;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund.MutualFundService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.payment.PaymentService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.sip.SIPService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.transaction.TransactionService;

import java.time.LocalDate;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces.Payable;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.payment.BankPayment;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.payment.CardPayment;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.payment.UpiPayment;

import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class InvestmentService {

//    private List<Investment> investmentList =
//            new ArrayList<>();


    private Scanner sc =
            new Scanner(System.in);

    private final InvestmentDBService investmentDBService =
            new InvestmentDBService();

    private final PortfolioDBService portfolioDBService =
            new PortfolioDBService();

    private final HoldingDBService holdingDBService =
            new HoldingDBService();
    private final InvestorDBService investorDBService=new InvestorDBService();

    private final MutualFundDBService mutualFundDBService =
            new MutualFundDBService();

    private MutualFundService mutualFundService;

    private PaymentService paymentService;

    private TransactionService transactionService;

    private PortfolioService portfolioService;

    private SIPService sipService;
    private int investmentYears;
    public InvestmentService(){

    }

    public UserDataValidation cardNumberValidate = (String str) -> {

        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException(
                    "Card number cannot be empty."
            );
        }

        boolean isValid = str.matches("^\\d{16}$");

        if (!isValid) {
            throw new UserDataValidationException(
                    "Card number must contain exactly 16 digits."
            );
        }

        return str;
    };


    public UserDataValidation accountNumberValidate = (String str) -> {

        if (str == null || str.trim().isEmpty()) {
            throw new UserDataValidationException(
                    "Account number cannot be empty."
            );
        }

        boolean isValid = str.matches("^\\d{12}$");

        if (!isValid) {
            throw new UserDataValidationException(
                    "Account number must contain exactly 12 digits."
            );
        }

        return str;
    };

    public InvestmentService(MutualFundService mutualFundService,
                             PortfolioService portfolioService,
                             PaymentService paymentService,
                             TransactionService transactionService,
                             SIPService sipService) {

        this.mutualFundService = mutualFundService;
        this.portfolioService = portfolioService;
        this.paymentService = paymentService;
        this.transactionService = transactionService;
        this.sipService = sipService;
    }
    public void startInvestment(Investor investor) {

        System.out.println("\n========== INVESTMENT ==========");

        System.out.println("Welcome "
                + investor.getName());

        String recommendedCategory =
                recommendFund(investor);

        System.out.println(
                "\nRecommended Category : "
                        + recommendedCategory);

        System.out.println();

        System.out.println("1. One Time Investment");

        System.out.println("2. SIP");

        System.out.print("Enter Choice : ");

        int choice = sc.nextInt();

        if(choice==1){

            startLumpSumInvestment(
                    investor,
                    recommendedCategory);

        }

        else if(choice==2){

            startSIPInvestment(
                    investor,
                    recommendedCategory);

        }

        else{

            System.out.println("Invalid Choice.");

        }

    }
    private String recommendFund(
            Investor investor){

        System.out.println();

        System.out.println("Enter Investment Period");

        System.out.println("1. 5 Years");

        System.out.println("2. 10 Years");

        System.out.println("3. 15 Years");

        System.out.print("Choice : ");

        int years =
                sc.nextInt();

        switch(years){

            case 5:
                investmentYears=5;
                investor.setRiskProfile("Low Risk Investor");
                investorDBService.updateInvestorRiskProfile(
                        investor.getUserId(),
                        investor.getRiskProfile()
                );

                System.out.println(
                        "Low Risk Investor");

                return "Debt Fund";

            case 10:
                investmentYears = 10;
                investor.setRiskProfile("Medium Risk Investor");
                investorDBService.updateInvestorRiskProfile(
                        investor.getUserId(),
                        investor.getRiskProfile()
                );
                System.out.println(
                        "Medium Risk Investor");

                return "Hybrid Fund";

            case 15:
                investmentYears = 15;
                investor.setRiskProfile("High Risk Investor");
                investorDBService.updateInvestorRiskProfile(
                        investor.getUserId(),
                        investor.getRiskProfile()
                );
                System.out.println(
                        "High Risk Investor");

                return "Equity Fund";

            default:

                System.out.println(
                        "Default Recommendation : Hybrid Fund");

                return "Hybrid Fund";
        }

    }

    private double calculateAnnualGain(double amount,
                                       double percentage) {

        return amount * percentage / 100;
    }

    private double calculateTotalGain(double annualGain) {

        return annualGain * investmentYears;
    }

    private void startLumpSumInvestment(Investor investor,
                                        String recommendedCategory) {

        System.out.println("\n========== LUMP SUM INVESTMENT ==========");

        // Step 1 : Choose Mutual Fund
        MutualFund mutualFund =
                mutualFundService.chooseMutualFund(recommendedCategory);


        try{
            if (mutualFund == null) {

                throw new MutualFundNotFoundException("Mutual fund is not initialised");




            }
        }catch (Exception e){
            System.out.println(e.getMessage());
            return;
        }
        System.out.println("\nFund Selected Successfully.");

        displayFundDetails(mutualFund);


        // Step 2 : Enter Amount
        System.out.print("\nEnter Investment Amount : $");

        double amount = sc.nextDouble();

        if (amount < mutualFund.getMinimumInvestment()) {

            try{
                throw new InvalidInvestmentException("Minimum Investment Amount is ₹"
                        + mutualFund.getMinimumInvestment()+"Please enter valid amount");
            } catch(Exception e){
                System.out.println(e.getMessage());
            }





            return;
        }
        if (amount > 1000000) {

            try{
                throw new InvalidInvestmentException("Maximum Investment Amount is $1000000"
                        +"Please enter valid amount");
            } catch(Exception e){
                System.out.println(e.getMessage());
            }





            return;
        }

        // Step 3 : Select Payment Method
        if (!processPayment(amount)) {

            System.out.println("Payment Failed.");

            return;
        }

        // Step 4 : Create Investment Object
        Investment investment =
                createInvestment(investor,
                        mutualFund,
                        amount);

        investmentDBService.insertInvestment(
                investment);

        BuyTransaction transaction =
                createBuyTransaction(amount,investor,mutualFund);

        transaction.executeTransaction();

        System.out.println("BEFORE TRANSACTION SERVICE inside investment service:");
        System.out.println("Investor = " +
                transaction.getInvestor().getUserId());

        System.out.println("Fund = " +
                transaction.getMutualFund().getFundId());

        transactionService.addTransaction(transaction);

        Holding holding =
                createHolding(
                        mutualFund,
                        amount,
                        investment.getUnitsPurchased());

        Portfolio portfolio =
                portfolioDBService.getPortfolioByUserId(
                        investor.getUserId());

    holding.setPortfolio(portfolio);

        holdingDBService.insertHolding(
                holding);

        portfolio.setLastActivityDate(
                DateUtil.getCurrentDate());

        portfolioDBService.updatePortfolio(
                portfolio);

        System.out.println("\nInvestment Successful.");
        System.out.println("--------------------------------");

        System.out.println("Expected Annual Gain : ₹"
                + investment.getAssetGainPerYear());

        System.out.println("Expected Total Gain (" +
                investmentYears +
                " Years) : ₹"
                + investment.getAssetGainTotalInvestedYears());

        System.out.println("\nInvestment Created Successfully.");
        portfolioService.displayPortfolioDetails(
                investor.getUserId());
        displayInvestmentDetails(investment);

    }

    private BuyTransaction createBuyTransaction(
            double amount,Investor investor,MutualFund mutualFund){

        BuyTransaction transaction =
                new BuyTransaction();

        transaction.setTransactionId(
                IdGeneratorUtil.generateTransactionId());

        transaction.setAmount(amount);

        transaction.setTransactionDateTime(
                DateUtil.getCurrentDateTime()
        );
        transaction.setInvestor(investor);
        transaction.setMutualFund(mutualFund);


        transaction.setTransactionStatus(
                "SUCCESS");

        transaction.setTransactionType(
                "BUY");



        return transaction;

    }



    private boolean processPayment(double amount) {

        System.out.println();

        System.out.println("Select Payment Method");

        System.out.println("1. UPI");

        System.out.println("2. Card");

        System.out.println("3. Bank");

        System.out.print("Choice : ");

        int choice = sc.nextInt();

        Payable paymentMethod = null;

        switch (choice) {

            case 1:

                while (true) {

                    try {
                        UpiPayment upiPayment =
                                new UpiPayment();
                        System.out.print(
                                "Enter UPI Id : ");

                        String upi =
                                sc.next();



                        upiPayment.setUpiId(upi);

                        System.out.println(
                                "Valid UPI ID Entered.");
                        paymentMethod=upiPayment;

                        break;

                    }

                    catch (UserDataValidationException e) {

                        System.out.println(
                                "Error: " + e.getMessage());
                    }
                }

                break;

            case 2:

                CardPayment card = new CardPayment();

                while (true) {
                    try {
                        System.out.print("Enter Card Number : ");

                        String cardNumber = sc.next();

                        card.setCardNumber(
                                cardNumberValidate.validate(cardNumber)
                        );

                        break;

                    } catch (UserDataValidationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }


                System.out.print("Enter Card Holder Name : ");

                card.setCardHolderName(
                        sc.next()
                );

                paymentMethod = card;

                break;
            case 3:

                BankPayment bank = new BankPayment();

                System.out.print("Enter Bank Name : ");

                bank.setBankName(
                        sc.next()
                );


                while (true) {
                    try {
                        System.out.print("Enter Account Number : ");

                        String accountNumber = sc.next();

                        bank.setAccountNumber(
                                accountNumberValidate.validate(accountNumber)
                        );

                        break;

                    } catch (UserDataValidationException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                }

                paymentMethod = bank;

                break;

            default:

                System.out.println("Invalid Payment Method.");

                return false;

        }

        boolean paymentStatus =
                paymentService.processPayment(
                        paymentMethod,
                        amount);

        if (paymentStatus) {

            paymentService.generateReceipt(
                    amount,
                    paymentMethod.getClass().getSimpleName());
        }

        return paymentStatus;

    }
    private Investment createInvestment(
            Investor investor,
            MutualFund mutualFund,
            double amount) {

        Investment investment = new Investment();

        // 1. Investment ID
        investment.setInvestmentId(
                IdGeneratorUtil.generateInvestmentId()
        );

        // 2. HAS-A Investor
        investment.setInvestor(investor);

        // 3. HAS-A MutualFund
        investment.setMutualFund(mutualFund);

        // 4. Amount
        investment.setAmount(amount);

        // 5. Activity Date
        investment.setActivityDate(
                DateUtil.getCurrentDate()
        );

        // 6. Investment Period
        investment.setInvestmentYears(
                investmentYears
        );

        // 7. Units Purchased
        double units =
                amount / mutualFund.getNav();

        investment.setUnitsPurchased(units);

        // 8. Annual Gain
        double annualGain =
                calculateAnnualGain(
                        amount,
                        mutualFund.getLumpSumGainPerYear()
                );

        investment.setAssetGainPerYear(
                annualGain
        );

        // 9. Total Gain
        double totalGain =
                calculateTotalGain(annualGain);

        investment.setAssetGainTotalInvestedYears(
                totalGain
        );

        return investment;
    }
    private void startSIPInvestment(
            Investor investor,
            String recommendedCategory) {

        System.out.println(
                "\n========== SIP INVESTMENT ==========");


        // =====================================================
        // 1. Choose Mutual Fund
        // =====================================================

        MutualFund mutualFund =
                mutualFundService
                        .chooseMutualFund(
                                recommendedCategory);

        if (mutualFund == null) {

            System.out.println(
                    "Fund Selection Failed.");

            return;
        }
        System.out.println("\nFund Selected Successfully.");

        displayFundDetails(mutualFund);


        // =====================================================
        // 2. Monthly Amount
        // =====================================================

        System.out.print(
                "Enter Monthly SIP Amount : ₹");

        double monthlyAmount =
                sc.nextDouble();

        if (monthlyAmount <
                mutualFund.getMinimumInvestment()) {

            try{
                throw new InvalidInvestmentException("Minimum Investment Amount is ₹"
                        + mutualFund.getMinimumInvestment()+"Please enter valid amount");
            } catch(Exception e){
                System.out.println(e.getMessage());
            }

            return;
        }
        if (monthlyAmount >
                100000) {

            try{
                throw new InvalidInvestmentException("Monthly maximum Investment Amount is $100000"
                        + "Please enter valid amount");
            } catch(Exception e){
                System.out.println(e.getMessage());
            }

            return;
        }



        // =====================================================
        // 3. Start Date
        // =====================================================

        LocalDate currentDate =
                DateUtil.getCurrentDate();

        LocalDate minimumStartDate =
                currentDate.plusDays(1);

        LocalDate startDate;

        while (true) {

            System.out.print(
                    "Enter Start Year : ");

            int year = sc.nextInt();

            System.out.print(
                    "Enter Month : ");

            int month = sc.nextInt();

            System.out.print(
                    "Enter Day : ");

            int day = sc.nextInt();

            try {

                startDate =
                        LocalDate.of(
                                year,
                                month,
                                day);

                if (startDate.isBefore(
                        minimumStartDate)) {

                    throw new InvalidDateException(
                            "SIP start date must be on or after "
                                    + minimumStartDate);
                }

                break;

            } catch (InvalidDateException e) {

                System.out.println(
                        e.getMessage());
            }
        }


        // =====================================================
        // 4. Payment
        // =====================================================

        if (!processPayment(monthlyAmount)) {

            System.out.println(
                    "Payment Failed.");

            return;
        }


        // =====================================================
        // 5. SIP SERVICE DOES EVERYTHING ELSE
        // =====================================================

        SIP sip =
                sipService.startSIP(
                        investor,
                        mutualFund,
                        monthlyAmount,
                        startDate,
                        investmentYears);


        System.out.println("Portfolio details");

        portfolioService.displayPortfolioDetails(
                investor.getUserId());

        // =====================================================
        // 6. Display result
        // =====================================================

        System.out.println(
                "\nSIP Started Successfully.");

        System.out.println(
                "--------------------------------");

        System.out.println(
                "Expected Annual Gain : ₹"
                        + sip.getAssetGainPerYear());

        System.out.println(
                "Expected Total Gain ("
                        + sip.getInvestmentYears()
                        + " Years) : ₹"
                        + sip.getAssetGainTotalInvestedYears());

        System.out.println(
                "\nSIP Created Successfully.");

//        System.out.println(sip);


    }





//    SIP sip =
//            sipService.createSIP(
//                    investor,
//                    mutualFund,
//                    monthlyAmount,
//                    startDate,
//                    investmentYears);
//
//    SIPTransaction transaction =
//            sipService.createSIPTransaction(
//                    investor,
//                    mutualFund,
//                    monthlyAmount);
//
//transaction.executeTransaction();

    private void displayFundDetails(MutualFund fund) {

        System.out.println("\n========================================");
        System.out.println("           FUND SELECTED");
        System.out.println("========================================");

        System.out.println("Fund ID          : " + fund.getFundId());
        System.out.println("Fund Name        : " + fund.getFundName());
        System.out.println("Category         : " + fund.getFundCategory());
        System.out.println("Fund House       : " + fund.getFundHouse());
        System.out.println("Risk Level       : " + fund.getRiskLevel());
        System.out.println("NAV              : ₹" + fund.getNav());
        System.out.println("Minimum Investment: ₹"
                + fund.getMinimumInvestment());

        System.out.println("========================================");
    }
    private void displayInvestmentDetails(Investment investment) {

        System.out.println("\n========================================");
        System.out.println("        INVESTMENT DETAILS");
        System.out.println("========================================");

        System.out.println("Investment ID       : "
                + investment.getInvestmentId());

        System.out.println("Investor ID         : "
                + investment.getInvestor().getUserId());

        System.out.println("Fund                : "
                + investment.getMutualFund().getFundName());

        System.out.println("Investment Amount   : ₹"
                + investment.getAmount());

        System.out.println("Units Purchased     : "
                + String.format("%.4f",
                investment.getUnitsPurchased()));

        System.out.println("Investment Period   : "
                + investment.getInvestmentYears()
                + " Years");

        System.out.println("Annual Gain         : ₹"
                + String.format("%.2f",
                investment.getAssetGainPerYear()));

        System.out.println("Total Expected Gain : ₹"
                + String.format("%.2f",
                investment.getAssetGainTotalInvestedYears()));

        System.out.println("Activity Date       : "
                + investment.getActivityDate());

        System.out.println("========================================");
    }

    public double calculateUnits(
            double amount,
            double nav) {

        return amount / nav;
    }

    public Holding createHolding(
            MutualFund mutualFund,
            double investedAmount,
            double unitsPurchased) {

        Holding holding =
                new Holding();

        holding.setHoldingId(
                IdGeneratorUtil.generateHoldingId());

        holding.setMutualFund(
                mutualFund);

        holding.setInvestedAmount(
                investedAmount);

        holding.setUnitsOwned(
                unitsPurchased);

        holding.setAverageNav(
                mutualFund.getNav());

        return holding;
    }



        public Investment searchInvestment(
                String investmentId){

            return investmentDBService
                    .getInvestmentById(
                            investmentId);
        }




    public void displayAllInvestments(){

        List<Investment> investments =
                investmentDBService
                        .getAllInvestments();

        if(investments.isEmpty()){

            System.out.println(
                    "No investments available.");

            return;
        }

        investments.forEach(
                System.out::println);
    }
    public double getTotalInvestmentAmount(){

        return investmentDBService
                .getAllInvestments()
                .stream()
                .mapToDouble(
                        Investment::getAmount)
                .sum();
    }

    public List<Investment> getInvestmentList() {
        return investmentDBService
                .getAllInvestments();
    }
}