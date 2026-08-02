package com.crimsonlogic.mutualfundinvestmentportfolio.utilities;

public class IdGeneratorUtil {

    private static long fundId = 500;
    private static long investorId = 1000;
    private static long portfolioId = 2000;
    private static long transactionId = 3000;
    private static long holdingId = 4000;
    private static long sipId = 5000;
    private static long investmentId = 6000;
    private static long redemptionId = 7000;
    private static long navHistoryId = 8000;

    private static long dividendId = 9000;



    public IdGeneratorUtil() {
    }

    public static String generateInvestorId() {
        investorId+=1;
        return "INV"+investorId;

    }

    public static String  generateFundId() {
        ++fundId;
        return "FND" + fundId;
    }

    public static String  generatePortfolioId() {
        ++portfolioId;
        return "PORT"+ portfolioId;
    }
    public static String  generateTransactionId() {
        ++transactionId;
        return "TXN"+ transactionId;
    }
    public static String  generateHoldingId() {
        ++holdingId;

        return  "HLD"+ holdingId;
    }
    public static String  generateSipId() {
        ++sipId;

        return  "SIP"+ sipId;
    }

    public static String  generateInvestmentId() {
        ++investmentId;

        return  "INVT"+ investmentId;
    }
    public static String  generateRedemptiontId() {
        ++redemptionId;

        return  "RED"+ redemptionId;
    }

    public static String generateDividendId() {

        ++dividendId;

        return "DIV" + dividendId;
    }
    public static String generateNavHistoryId() {

        ++navHistoryId;

        return "NAV" + navHistoryId;
    }



}