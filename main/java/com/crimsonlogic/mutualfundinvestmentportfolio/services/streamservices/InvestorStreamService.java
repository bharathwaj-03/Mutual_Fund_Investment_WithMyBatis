package com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class InvestorStreamService {

    // 1. Active Investors

    public List<Investor> getActiveInvestors(
            List<Investor> investors) {

        return investors.stream()
                .filter(Investor::isActive)
                .toList();
    }


    // 2. Group by Risk Profile

    public Map<String, List<Investor>>
    groupInvestorsByRiskProfile(
            List<Investor> investors) {

        return investors.stream()
                .collect(
                        Collectors.groupingBy(
                                Investor::getRiskProfile
                        )
                );
    }


    // 3. Find Investor by ID

    public Optional<Investor>
    findInvestorById(
            List<Investor> investors,
            String investorId) {

        return investors.stream()
                .filter(investor ->
                        investor.getUserId()
                                .equals(investorId))
                .findFirst();
    }
    public void displayInvestorsSortedByNameComparator(
            List<Investor> investors) {

        System.out.println(
                "\n===== INVESTORS SORTED BY NAME (COMPARATOR) =====");

        investors.stream()
                .sorted((i1, i2) ->
                        i1.getName()
                                .compareToIgnoreCase(
                                        i2.getName()))
                .forEach(i ->
                        System.out.println(
                                i.getName()));
    }

    public void displayInvestorsSortedComparable(
            List<Investor> investors) {

        System.out.println(
                "\n===== INVESTORS SORTED (COMPARABLE) =====");

        investors.stream()
                .sorted()
                .forEach(i ->
                        System.out.println(
                                i.getName()));
    }
}