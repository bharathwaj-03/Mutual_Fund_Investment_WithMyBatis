package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.FinancialActivity;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;

import java.time.LocalDate;
import java.util.Objects;

public class SIP  {


    private String investorId;
 //   private String fundId;
    private double assetGainPerYear;
    private double assetGainTotalInvestedYears;
    private LocalDate activityDate;
    private double monthlyAmount;
  //  private String sipId;
  private Investor investor;

    private MutualFund mutualFund;
    private int investmentYears;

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

    public LocalDate getActivityDate() {
        return activityDate;
    }

    public void setActivityDate(LocalDate activityDate) {
        this.activityDate = activityDate;
    }



    public String getSipId() {
        return sipId;
    }

    public void setSipId(String sipId) {
        this.sipId = sipId;
    }

    private LocalDate startDate;
    private LocalDate nextInstallmentDate;

    private String sipStatus;

    public double getUnitsPurchased() {
        return unitsPurchased;
    }

    public void setUnitsPurchased(double unitsPurchased) {
        this.unitsPurchased = unitsPurchased;
    }

    private double unitsPurchased;

    public SIP() {
    }


    public SIP(String investorId, String fundId, double monthlyAmount, LocalDate startDate, LocalDate nextInstallmentDate, String sipStatus) {
        this.investorId = investorId;
        this.fundId = fundId;
        this.monthlyAmount = monthlyAmount;
        this.startDate = startDate;
        this.nextInstallmentDate = nextInstallmentDate;
        this.sipStatus = sipStatus;
    }

//    public SIP(long activityId, double amount, LocalDate activityDate, long investorId, long fundId, double monthlyAmount, LocalDate startDate, LocalDate nextInstallmentDate, String sipStatus) {
//        super(activityId, amount, activityDate);
//        this.investorId = investorId;
//        this.fundId = fundId;
//        this.monthlyAmount = monthlyAmount;
//        this.startDate = startDate;
//        this.nextInstallmentDate = nextInstallmentDate;
//        this.sipStatus = sipStatus;
//    }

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

    public double getMonthlyAmount() {
        return monthlyAmount;
    }

    public void setMonthlyAmount(double monthlyAmount) {
        this.monthlyAmount = monthlyAmount;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public LocalDate getNextInstallmentDate() {
        return nextInstallmentDate;
    }

    public void setNextInstallmentDate(LocalDate nextInstallmentDate) {
        this.nextInstallmentDate = nextInstallmentDate;
    }

    public String getSipStatus() {
        return sipStatus;
    }

    public void setSipStatus(String sipStatus) {
        this.sipStatus = sipStatus;
    }

    @Override
    public String toString() {
        return "SIP{" +
                "investorId=" + investorId +
                ", fundId=" + fundId +
                ", monthlyAmount=" + monthlyAmount +
                ", startDate=" + startDate +
                ", nextInstallmentDate=" + nextInstallmentDate +
                ", sipStatus='" + sipStatus + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SIP sip = (SIP) o;
        return investorId == sip.investorId && fundId == sip.fundId && Double.compare(monthlyAmount, sip.monthlyAmount) == 0 && Objects.equals(startDate, sip.startDate) && Objects.equals(nextInstallmentDate, sip.nextInstallmentDate) && Objects.equals(sipStatus, sip.sipStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(investorId, fundId, monthlyAmount, startDate, nextInstallmentDate, sipStatus);
    }
}