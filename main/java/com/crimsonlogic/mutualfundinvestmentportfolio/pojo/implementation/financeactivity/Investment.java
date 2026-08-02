package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.FinancialActivity;

import java.util.Objects;

public class Investment extends FinancialActivity {


    private String investorId;
    private String fundId;
    private double assetGainPerYear;
    private double assetGainTotalInvestedYears;
    private double unitsPurchased;
    private int investmentYears;
    private String investmentId;

    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public int getInvestmentYears() {
        return investmentYears;
    }

    public void setInvestmentYears(int investmentYears) {
        this.investmentYears = investmentYears;
    }

    public double getAssetGainPerYear() {
        return assetGainPerYear;
    }

    public void setAssetGainPerYear(double assetGainPerYear) {
        this.assetGainPerYear = assetGainPerYear;
    }

    public double getAssetGainTotalInvestedYears() {
        return assetGainTotalInvestedYears;
    }

    public void setAssetGainTotalInvestedYears(double assetGainTotalInvestedYears) {
        this.assetGainTotalInvestedYears = assetGainTotalInvestedYears;
    }

    public Investment() {
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public String getFundId() {
        return fundId;
    }

    public void setFundId(String fundId) {
        this.fundId = fundId;
    }

    public double getUnitsPurchased() {
        return unitsPurchased;
    }

    public void setUnitsPurchased(double unitsPurchased) {
        this.unitsPurchased = unitsPurchased;
    }

    public Investment(String investorId, String fundId, double unitsPurchased) {
        this.investorId = investorId;
        this.fundId = fundId;
        this.unitsPurchased = unitsPurchased;
    }

//    public Investment(long activityId, double amount, LocalDate activityDate, long investorId, long fundId, double unitsPurchased) {
//        super(activityId, amount, activityDate);
//        this.investorId = investorId;
//        this.fundId = fundId;
//        this.unitsPurchased = unitsPurchased;
//    }

    @Override
    public String toString() {
        return "Investment{" +
                "investorId=" + investorId +
                ", fundId=" + fundId +
                ", unitsPurchased=" + unitsPurchased +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Investment that = (Investment) o;
        return investorId == that.investorId && fundId == that.fundId && Double.compare(unitsPurchased, that.unitsPurchased) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(investorId, fundId, unitsPurchased);
    }
}