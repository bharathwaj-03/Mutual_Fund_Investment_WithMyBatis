package com.crimsonlogic.mutualfundinvestmentportfolio.services.sip;

import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.HoldingDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.PortfolioDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.SIPDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;

import java.util.ArrayList;
import java.util.*;

public class SIPService {

  //  private final List<SIP> sipList = new ArrayList<>();
  private final SIPDBService sipDBService =
          new SIPDBService();

    private final HoldingDBService holdingDBService =
            new HoldingDBService();

    private final PortfolioDBService portfolioDBService =
            new PortfolioDBService();
    public void createSIP(SIP sip) {

        sipDBService.insertSIP(sip);

        System.out.println(
                "SIP created successfully."
        );
        System.out.println("SIP LIST: "+sipList);
    }

    public SIP searchSIP(String sipId) {

     return   sipDBService.insertSIP(sip);
    }

    public void modifySIP(String sipId,
                          double newMonthlyAmount) {

        sipDBService.updateSIP(sip);
    }

    public void cancelSIP(String sipId) {

        sip.setSipStatus("CANCELLED");

        sipDBService.updateSIP(sip);
    }

    public void viewAllSIPs() {

        sipDBService
                .getAllSIPs();
    }



    public void executeInstallment(SIP sip,
                                   MutualFund mutualFund,
                                   Portfolio portfolio,String holdingId) {

        double units =
                sip.getMonthlyAmount() / mutualFund.getNav();

        sip.setUnitsPurchased(units);

        Holding holding = new Holding();

        holding.setHoldingId(holdingId);
        holding.setMutualFund(mutualFund);
        holding.setInvestedAmount(sip.getMonthlyAmount());
        holding.setUnitsOwned(units);
        holding.setAverageNav(mutualFund.getNav());

        holding.setPortfolioId(
                portfolio.getPortfolioId());

        holdingDBService
                .insertHolding(holding);

        sip.setNextInstallmentDate(
                sip.getNextInstallmentDate()
                        .plusMonths(1));

        sipDBService.updateSIP(sip);

    }

    public List<SIP> getSipList() {
        return sipList;
    }
}