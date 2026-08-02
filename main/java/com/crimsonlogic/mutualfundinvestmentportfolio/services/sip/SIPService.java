package com.crimsonlogic.mutualfundinvestmentportfolio.services.sip;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;

import java.util.ArrayList;
import java.util.*;

public class SIPService {

    private final List<SIP> sipList = new ArrayList<>();

    public void createSIP(SIP sip) {

        sipList.add(sip);

        System.out.println(
                "SIP created successfully."
        );
        System.out.println("SIP LIST: "+sipList);
    }

    public SIP searchSIP(String sipId) {

        for (SIP sip : sipList) {

            if (sip.getSipId() == sipId) {
                return sip;
            }
        }

        return null;
    }

    public void modifySIP(String sipId,
                          double newMonthlyAmount) {

        SIP sip = searchSIP(sipId);

        if (sip != null) {

            sip.setMonthlyAmount(
                    newMonthlyAmount
            );

            System.out.println(
                    "SIP updated successfully."
            );

        } else {

            System.out.println(
                    "SIP not found."
            );
        }
    }

    public void cancelSIP(String sipId) {

        SIP sip = searchSIP(sipId);

        if (sip != null) {

            sip.setSipStatus("CANCELLED");

            System.out.println(
                    "SIP cancelled successfully."
            );

        } else {

            System.out.println(
                    "SIP not found."
            );
        }
    }

    public void viewAllSIPs() {

        if (sipList.isEmpty()) {

            System.out.println(
                    "No SIPs available."
            );

            return;
        }

        sipList.forEach(System.out::println);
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

        portfolio.getHoldings().add(holding);

        sip.setNextInstallmentDate(
                sip.getNextInstallmentDate().plusMonths(1)
        );
    }

    public List<SIP> getSipList() {
        return sipList;
    }
}