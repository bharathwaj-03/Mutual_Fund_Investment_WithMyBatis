package com.crimsonlogic.mutualfundinvestmentportfolio.services.sip;

import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.*;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction.SIPTransaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.IdGeneratorUtil;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class SIPService {

    private final SIPDBService sipDBService =
            new SIPDBService();

    private final HoldingDBService holdingDBService =
            new HoldingDBService();

    private final PortfolioDBService portfolioDBService =
            new PortfolioDBService();

    private final MutualFundDBService mutualFundDBService =
            new MutualFundDBService();

    private final TransactionDBService transactionDBService =
            new TransactionDBService();


    // =========================================================
    // CREATE SIP
    // =========================================================

    public SIP createSIP(
            Investor investor,
            MutualFund mutualFund,
            double monthlyAmount,
            LocalDate startDate,
            int investmentYears){

        double units =
                monthlyAmount / mutualFund.getNav();

        SIP sip = new SIP();

        sip.setSipId(
                IdGeneratorUtil.generateSipId());

        sip.setInvestor(investor);

        sip.setMutualFund(mutualFund);

        sip.setMonthlyAmount(monthlyAmount);
        sip.setInvestmentYears(investmentYears);
        double annualGain =
                monthlyAmount
                        * mutualFund.getSipGainPerYear()
                        / 100;

        double totalGain =
                annualGain * investmentYears;

        sip.setAssetGainPerYear(annualGain);

        sip.setAssetGainTotalInvestedYears(totalGain);

        sip.setUnitsPurchased(units);

        sip.setActivityDate(
                DateUtil.getCurrentDate());

        sip.setStartDate(startDate);

        sip.setNextInstallmentDate(startDate);

        sip.setSipStatus("ACTIVE");

        sipDBService.insertSIP(sip);

        System.out.println(
                "SIP created successfully.");

        return sip;
    }


    // =========================================================
    // SEARCH SIP
    // =========================================================

    public SIP searchSIP(String sipId) {

        return sipDBService
                .getSIPById(sipId);
    }


    // =========================================================
    // MODIFY SIP
    // =========================================================

    public void modifySIP(
            String sipId,
            double newMonthlyAmount) {

        SIP sip =
                sipDBService.getSIPById(sipId);

        if (sip == null) {

            System.out.println(
                    "SIP not found.");

            return;
        }

        sip.setMonthlyAmount(
                newMonthlyAmount);

        sipDBService.updateSIP(sip);

        System.out.println(
                "SIP updated successfully.");
    }


    // =========================================================
    // CANCEL SIP
    // =========================================================

    public void cancelSIP(String sipId) {

        SIP sip =
                sipDBService.getSIPById(sipId);

        if (sip == null) {

            System.out.println(
                    "SIP not found.");

            return;
        }

        sip.setSipStatus("CANCELLED");

        sipDBService.updateSIP(sip);

        System.out.println(
                "SIP cancelled successfully.");
    }


    // =========================================================
    // VIEW ALL SIPS
    // =========================================================

    public void viewAllSIPs() {

        List<SIP> sips =
                sipDBService.getAllSIPs();

        if (sips.isEmpty()) {

            System.out.println(
                    "No SIPs available.");

            return;
        }

        sips.forEach(
                System.out::println);
    }


    // =========================================================
    // CREATE SIP TRANSACTION
    // =========================================================

    public SIPTransaction createSIPTransaction(
            Investor investor,
            MutualFund mutualFund,
            double monthlyAmount) {

        SIPTransaction transaction =
                new SIPTransaction();

        transaction.setTransactionId(
                IdGeneratorUtil.generateTransactionId());

        transaction.setInvestor(investor);

        transaction.setMutualFund(mutualFund);

        transaction.setAmount(monthlyAmount);

        transaction.setTransactionType("SIP");

        transaction.setTransactionStatus("SUCCESS");

        transaction.setTransactionDateTime(
                LocalDateTime.now());

        transaction.executeTransaction();

        transactionDBService
                .insertTransaction(transaction);

        return transaction;
    }


    // =========================================================
    // EXECUTE SIP INSTALLMENT
    // =========================================================

    public void executeInstallment(
            SIP sip,
            Investor investor,
            MutualFund mutualFund,
            Portfolio portfolio) {

        double units =
                sip.getMonthlyAmount()
                        / mutualFund.getNav();

        sip.setUnitsPurchased(units);

        // Create holding
        Holding holding = new Holding();

        holding.setHoldingId(
                IdGeneratorUtil.generateHoldingId());

        holding.setMutualFund(
                mutualFund);

        holding.setInvestedAmount(
                sip.getMonthlyAmount());

        holding.setUnitsOwned(
                units);

        holding.setAverageNav(
                mutualFund.getNav());

// IMPORTANT: Set HAS-A Portfolio relationship
        holding.setPortfolio(portfolio);

// Insert holding
        holdingDBService.insertHolding(
                holding);

        // Update SIP next installment date

        sip.setNextInstallmentDate(
                sip.getNextInstallmentDate()
                        .plusMonths(1));

        sip.setActivityDate(
                DateUtil.getCurrentDate());

        sipDBService.updateSIP(sip);


        // Update portfolio activity

        portfolio.setLastActivityDate(
                DateUtil.getCurrentDate());

        portfolioDBService.updatePortfolio(
                portfolio);
    }


    // =========================================================
    // START COMPLETE SIP INVESTMENT
    // =========================================================

    public SIP startSIP(
            Investor investor,
            MutualFund mutualFund,
            double monthlyAmount,
            LocalDate startDate,
            int investmentYears) {

        // 1. Create SIP
        SIP sip =
                createSIP(
                        investor,
                        mutualFund,
                        monthlyAmount,
                        startDate,
                        investmentYears);


        // 2. Create first SIP transaction
        createSIPTransaction(
                investor,
                mutualFund,
                monthlyAmount);


        // 3. Find investor portfolio
        Portfolio portfolio =
                portfolioDBService
                        .getPortfolioByUserId(
                                investor.getUserId());

        if (portfolio == null) {

            System.out.println(
                    "Portfolio not found.");

            return sip;
        }


        // 4. Create first holding
        executeInstallment(
                sip,
                investor,
                mutualFund,
                portfolio);


        return sip;
    }
}