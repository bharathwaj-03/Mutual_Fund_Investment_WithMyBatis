package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;

public class EquityFund extends MutualFund {



//    int minimumInvestment=1000;
//
//    double sipGainPerYear;
//    double lumpSumGainPerYear;



    @Override

    public String toString() {

        return "EquityFund{" +
                "fundId=" + getFundId() +
                ", fundName='" + getFundName() + '\'' +
                ", category='" + getFundCategory() + '\'' +
                ", nav=" + getNav() +
                ", minimumInvestment=" + getMinimumInvestment() +
                ", riskLevel='" + getRiskLevel() + '\'' +
                '}';
    }
}
