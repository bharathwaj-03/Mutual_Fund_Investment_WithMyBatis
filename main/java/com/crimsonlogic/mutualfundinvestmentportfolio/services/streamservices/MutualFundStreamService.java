package com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MutualFundStreamService {


    // 1. Filter by Category

    public List<MutualFund> filterFundsByCategory(
            List<MutualFund> funds,
            String category) {

        return funds.stream()
                .filter(fund ->
                        fund.getFundCategory()
                                .equalsIgnoreCase(category))
                .toList();
    }


    // 2. High Risk Funds

    public List<MutualFund> getHighRiskFunds(
            List<MutualFund> funds) {

        return funds.stream()
                .filter(fund ->
                        "HIGH".equalsIgnoreCase(
                                fund.getRiskLevel()))
                .toList();
    }


    // 3. Sort Funds by NAV

    public List<MutualFund> sortFundsByNAV(
            List<MutualFund> funds) {

        return funds.stream()
                .sorted(
                        java.util.Comparator
                                .comparingDouble(
                                        MutualFund::getNav))
                .toList();
    }


    // 4. Top 5 Funds

    public List<MutualFund> getTop5PerformingFunds(
            List<MutualFund> funds) {

        return funds.stream()
                .sorted(
                        java.util.Comparator
                                .comparingDouble(
                                        MutualFund::getNav)
                                .reversed())
                .limit(5)
                .toList();
    }


    // 5. Lowest NAV Fund

    public Optional<MutualFund>
    getLowestPerformingFund(
            List<MutualFund> funds) {

        return funds.stream()
                .min(
                        java.util.Comparator
                                .comparingDouble(
                                        MutualFund::getNav));
    }


    // 6. Highest NAV Fund

    public Optional<MutualFund>
    getHighestNAVFund(
            List<MutualFund> funds) {

        return funds.stream()
                .max(
                        java.util.Comparator
                                .comparingDouble(
                                        MutualFund::getNav));
    }


    // 7. Group by Category

    public Map<String, List<MutualFund>>
    groupFundsByCategory(
            List<MutualFund> funds) {

        return funds.stream()
                .collect(
                        Collectors.groupingBy(
                                MutualFund::getFundCategory
                        )
                );
    }


    // 8. Distinct Categories

    public List<String>
    getDistinctCategories(
            List<MutualFund> funds) {

        return funds.stream()
                .map(MutualFund::getFundCategory)
                .distinct()
                .toList();
    }


    // 9. Join Fund Names

    public String joinFundNames(
            List<MutualFund> funds) {

        return funds.stream()
                .map(MutualFund::getFundName)
                .collect(
                        Collectors.joining(", ")
                );
    }


    // 10. Immutable Fund List

    public List<MutualFund>
    getImmutableFundList(
            List<MutualFund> funds) {

        return funds.stream()
                .collect(
                        Collectors.toUnmodifiableList());
    }

    public void displayFundsSortedByNameComparator(
            List<MutualFund> funds) {

        System.out.println(
                "\n===== FUNDS SORTED BY NAME (COMPARATOR) =====");

        funds.stream()
                .sorted((f1, f2) ->
                        f1.getFundName()
                                .compareToIgnoreCase(
                                        f2.getFundName()))
                .forEach(f ->
                        System.out.println(
                                f.getFundName()));
    }

    public void displayFundsSortedComparable(
            List<MutualFund> funds) {

        System.out.println(
                "\n===== FUNDS SORTED (COMPARABLE) =====");

        funds.stream()
                .sorted()
                .forEach(f ->
                        System.out.println(
                                f.getFundName()));
    }
}