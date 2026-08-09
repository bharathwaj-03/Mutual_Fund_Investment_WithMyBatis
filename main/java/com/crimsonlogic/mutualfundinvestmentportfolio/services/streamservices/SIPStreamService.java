package com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SIPStreamService {


    public List<SIP> getOpenSIPs(
            List<SIP> sipList) {

        return sipList.stream()
                .filter(sip ->
                        "ACTIVE".equalsIgnoreCase(
                                sip.getSipStatus()))
                .toList();
    }


    public double calculateTotalSIPInvestments(
            List<SIP> sipList) {

        return sipList.stream()
                .mapToDouble(
                        SIP::getMonthlyAmount)
                .sum();
    }


    public List<SIP> getOverdueSIPs(
            List<SIP> sipList) {

        return sipList.stream()
                .filter(sip ->
                        sip.getNextInstallmentDate()
                                .isBefore(LocalDate.now()))
                .toList();
    }


    public boolean areAllSIPsActive(
            List<SIP> sipList) {

        return sipList.stream()
                .allMatch(sip ->
                        "ACTIVE".equalsIgnoreCase(
                                sip.getSipStatus()));
    }
}