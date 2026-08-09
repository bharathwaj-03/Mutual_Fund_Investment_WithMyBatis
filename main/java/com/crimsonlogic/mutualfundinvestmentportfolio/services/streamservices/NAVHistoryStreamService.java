package com.crimsonlogic.mutualfundinvestmentportfolio.services.streamservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.nav.NAVHistory;

import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.Comparator;

public class NAVHistoryStreamService {


    public DoubleSummaryStatistics
    getNewNAVSummaryStatistics(
            List<NAVHistory> historyList) {

        return historyList.stream()
                .mapToDouble(
                        NAVHistory::getNewNav)
                .summaryStatistics();
    }


    public Optional<NAVHistory>
    getLatestNAVChange(
            List<NAVHistory> historyList) {

        return historyList.stream()
                .max(
                        Comparator.comparing(
                                NAVHistory::getChangeDate));
    }


    public List<NAVHistory>
    getNAVIncreases(
            List<NAVHistory> historyList) {

        return historyList.stream()
                .filter(history ->
                        history.getNewNav()
                                > history.getOldNav())
                .toList();
    }


    public List<NAVHistory>
    getNAVDecreases(
            List<NAVHistory> historyList) {

        return historyList.stream()
                .filter(history ->
                        history.getNewNav()
                                < history.getOldNav())
                .toList();
    }
}