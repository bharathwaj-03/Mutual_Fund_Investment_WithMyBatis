package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Portfolio {

    private String portfolioId;
   // private String investorId;
    private Investor investor;
    private List<Holding> holdings = new ArrayList<>();

    private LocalDate lastActivityDate;

    public LocalDate getLastActivityDate() {
        return lastActivityDate;
    }

    public void setLastActivityDate(LocalDate lastActivityDate) {
        this.lastActivityDate = lastActivityDate;
    }

    public Portfolio() {
    }

    public Portfolio(String portfolioId, String investorId,LocalDate lastActivityDate) {
        this.portfolioId = portfolioId;
        this.investorId = investorId;
        this.lastActivityDate=lastActivityDate;
    }

    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getInvestorId() {
        return investorId;
    }

    public void setInvestorId(String investorId) {
        this.investorId = investorId;
    }

    public List<Holding> getHoldings() {
        return holdings;
    }

    public void setHoldings(List<Holding> holdings) {
        this.holdings = holdings;
    }



    @Override
    public String toString() {
        return "Portfolio{" +
                "portfolioId=" + portfolioId +
                ", investorId=" + investorId +
                ", holdings=" + holdings +
                ", lastActivityDate=" + lastActivityDate +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Portfolio portfolio = (Portfolio) o;
        return portfolioId == portfolio.portfolioId && investorId == portfolio.investorId && Objects.equals(holdings, portfolio.holdings) && Objects.equals(lastActivityDate, portfolio.lastActivityDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(portfolioId, investorId, holdings, lastActivityDate);
    }
}
