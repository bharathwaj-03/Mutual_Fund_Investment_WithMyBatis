package com.crimsonlogic.mutualfundinvestmentportfolio.services.investment;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InvalidDateException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.InvalidInvestmentException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.MutualFundNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.exception.StringValidationException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.HoldingDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.InvestmentDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.MutualFundDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.PortfolioDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Investment;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction.BuyTransaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction.SIPTransaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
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

                System.out.println(
                        "Low Risk Investor");

                return "Debt Fund";

            case 10:
                investmentYears = 10;
                investor.setRiskProfile("Medium Risk Investor");
                System.out.println(
                        "Medium Risk Investor");

                return "Hybrid Fund";

            case 15:
                investmentYears = 15;
                investor.setRiskProfile("High Risk Investor");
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
                createBuyTransaction(amount);

        transaction.executeTransaction();

        transactionService.addTransaction(transaction);

        Holding holding =
                createHolding(
                        mutualFund,
                        amount,
                        investment.getUnitsPurchased());

        Portfolio portfolio =
                portfolioDBService.getPortfolioByUserId(
                        investor.getUserId());

        holding.setPortfolioId(
                portfolio.getPortfolioId());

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

        System.out.println(investment);

    }

    private BuyTransaction createBuyTransaction(
            double amount){

        BuyTransaction transaction =
                new BuyTransaction();

        transaction.setTransactionId(
                IdGeneratorUtil.generateTransactionId());

        transaction.setAmount(amount);

        transaction.setTransactionDateTime(
                DateUtil.getCurrentDateTime()
        );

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

                    catch (StringValidationException e) {

                        System.out.println(
                                "Error: " + e.getMessage());
                    }
                }

                break;

            case 2:

                CardPayment card =
                        new CardPayment();

                System.out.print("Enter Card Number : ");

                card.setCardNumber(sc.next());

                System.out.print("Enter Card Holder Name : ");

                card.setCardHolderName(sc.next());

                paymentMethod = card;

                break;

            case 3:

                BankPayment bank =
                        new BankPayment();

                System.out.print("Enter Bank Name : ");

                bank.setBankName(sc.next());

                System.out.print("Enter Account Number : ");

                bank.setAccountNumber(sc.next());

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

    private Investment createInvestment(Investor investor,
                                        MutualFund mutualFund,
                                        double amount) {

        Investment investment =
                new Investment();

        investment.setActivityId(
                System.currentTimeMillis());

        investment.setInvestorId(
                investor.getUserId());

        investment.setFundId(
                mutualFund.getFundId());

        investment.setAmount(
                amount);

        investment.setActivityDate(
                LocalDate.now());
        investment.setInvestmentYears(investmentYears);

        double annualGain =
                calculateAnnualGain(
                        amount,
                        mutualFund.getLumpSumGainPerYear());

        double totalGain =
                calculateTotalGain(
                        annualGain);

        investment.setAssetGainPerYear(
                annualGain);

        investment.setAssetGainTotalInvestedYears(
                totalGain);

        double units =
                amount /
                        mutualFund.getNav();

        investment.setUnitsPurchased(
                units);

        return investment;

    }
    private void startSIPInvestment(Investor investor,
                                    String recommendedCategory) {

        System.out.println("\n========== SIP INVESTMENT ==========");

        // Step 1 : Choose Mutual Fund
        MutualFund mutualFund =
                mutualFundService.chooseMutualFund(recommendedCategory);

        if (mutualFund == null) {

            System.out.println("Fund Selection Failed.");

            return;
        }

        // Step 2 : Monthly Amount
        System.out.print("Enter Monthly SIP Amount : $");

        double monthlyAmount = sc.nextDouble();

        if(monthlyAmount < mutualFund.getMinimumInvestment()){

            try{
                throw new InvalidInvestmentException("Minimum Investment Amount is ₹"
                        + mutualFund.getMinimumInvestment()+"Please enter valid amount");
            } catch(Exception e){
                System.out.println(e.getMessage());
            }
            return;
        }



        // Step 3 : Start Date

        LocalDate currentDate = DateUtil.getCurrentDate();
        LocalDate minimumStartDate = currentDate.plusDays(1);

        LocalDate startDate;

        while (true) {

            System.out.print("Enter Start Year : ");
            int year = sc.nextInt();

            System.out.print("Enter Month : ");
            int month = sc.nextInt();

            System.out.print("Enter Day : ");
            int day = sc.nextInt();

            try {

                startDate = LocalDate.of(year, month, day);

                if (startDate.isBefore(minimumStartDate)) {

                    throw new InvalidDateException(
                            "SIP start date must be on or after "
                                    + minimumStartDate);
                }

                break;

            } catch (InvalidDateException e) {

                System.out.println(e.getMessage());

            }
        }

        // Step 4 : First Payment

        if(!processPayment(monthlyAmount)){

            System.out.println("Payment Failed.");

            return;
        }

        // Step 5 : Create SIP

        SIP sip =
                createSIP(investor,
                        mutualFund,
                        monthlyAmount,
                        startDate);

        sipService.createSIP(sip);

        SIPTransaction transaction =
                createSIPTransaction(
                        monthlyAmount);

        transaction.executeTransaction();

        transactionService.addTransaction(
                transaction);

        Holding holding =
                createHolding(
                        mutualFund,
                        monthlyAmount,
                        sip.getUnitsPurchased());

        Portfolio portfolio =
                portfolioDBService.getPortfolioByUserId(
                        investor.getUserId());

        holding.setPortfolioId(
                portfolio.getPortfolioId());

        holdingDBService.insertHolding(
                holding);

        portfolio.setLastActivityDate(
                DateUtil.getCurrentDate());

        portfolioDBService.updatePortfolio(
                portfolio);

        System.out.println(
                "\nSIP Started Successfully.");
        System.out.println("--------------------------------");

        System.out.println("Expected Annual Gain : ₹"
                + sip.getAssetGainPerYear());

        System.out.println("Expected Total Gain (" +
                investmentYears +
                " Years) : ₹"
                + sip.getAssetGainTotalInvestedYears());


        System.out.println("\nSIP Created Successfully.");

        System.out.println(sip);

    }



    private SIP createSIP(Investor investor,
                          MutualFund mutualFund,
                          double monthlyAmount,
                          LocalDate startDate){

        SIP sip = new SIP();

        sip.setSipId(
                IdGeneratorUtil.generateSipId());

        sip.setInvestorId(
                investor.getUserId());

        sip.setFundId(
                mutualFund.getFundId());

        sip.setMonthlyAmount(
                monthlyAmount);

        sip.setStartDate(
                startDate);

        sip.setNextInstallmentDate(
                startDate.plusMonths(1));

        sip.setSipStatus(
                "ACTIVE");

        sip.setInvestmentYears(investmentYears);

        double units =
                monthlyAmount /
                        mutualFund.getNav();

        sip.setUnitsPurchased(
                units);

        sip.setActivityDate(
                DateUtil.getCurrentDate());

        double annualGain =
                calculateAnnualGain(
                        monthlyAmount,
                        mutualFund.getSipGainPerYear());

        double totalGain =
                calculateTotalGain(
                        annualGain);

        sip.setAssetGainPerYear(
                annualGain);

        sip.setAssetGainTotalInvestedYears(
                totalGain);



        return sip;

    }



    private SIPTransaction createSIPTransaction(
            double amount){

        SIPTransaction transaction =
                new SIPTransaction();

        transaction.setTransactionId(
                IdGeneratorUtil.generateTransactionId());

        transaction.setAmount(
                amount);

        transaction.setTransactionDateTime(
                DateUtil.getCurrentDateTime());

        transaction.setTransactionStatus(
                "SUCCESS");

        transaction.setTransactionType(
                "SIP");

        return transaction;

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