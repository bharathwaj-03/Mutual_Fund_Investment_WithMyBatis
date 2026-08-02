package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;

public class DebtFund extends MutualFund {


    int minimumInvestment=250;
    double sipGainPerYear;
    double lumpSumGainPerYear;

    public void setSipGainPerYear(double sipGainPerYear) {
        this.sipGainPerYear = sipGainPerYear;
    }

    public void setLumpSumGainPerYear(double lumpSumGainPerYear) {
        this.lumpSumGainPerYear = lumpSumGainPerYear;
    }

    public double getSipGainPerYear(){
        return 4.5;
    }
    public double getLumpSumGainPerYear(){
        return 6.5;
    }



    public int getMinimumInvestment() {
        return minimumInvestment;
    }

    public void setMinimumInvestment(int minimumInvestment) {
        this.minimumInvestment = minimumInvestment;
    }




    @Override
    public String toString() {

        return "DebtFund{" +
                "fundId=" + getFundId() +
                ", fundName='" + getFundName() + '\'' +
                ", category='" + getFundCategory() + '\'' +
                ", nav=" + getNav() +
                ", minimumInvestment=" + getMinimumInvestment() +
                ", riskLevel='" + getRiskLevel() + '\'' +
                '}';
    }
}
