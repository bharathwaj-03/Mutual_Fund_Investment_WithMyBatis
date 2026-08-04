package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.fund;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;

public class DebtFund extends MutualFund {



//private int minimumInvestment;
//
//
//
//
//
//
//    public int getMinimumInvestment() {
//        return minimumInvestment;
//    }
//
//    public void setMinimumInvestment(int minimumInvestment) {
//        this.minimumInvestment = minimumInvestment;
//    }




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
