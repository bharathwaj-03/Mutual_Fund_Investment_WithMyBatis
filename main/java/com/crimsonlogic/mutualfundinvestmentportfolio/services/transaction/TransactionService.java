package com.crimsonlogic.mutualfundinvestmentportfolio.services.transaction;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.TransactionNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.TransactionDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TransactionService {

//    private final List<Transaction> transactionList =
//            new ArrayList<>();
//
//    private final PriorityQueue<Transaction> transactionQueue =
//            new PriorityQueue<>(
//                    Comparator.comparing(
//                            Transaction::getTransactionDateTime
//                    ).reversed()
//            );

    private final TransactionDBService transactionDBService =
            new TransactionDBService();

    public void addTransaction(
            Transaction transaction) {

        System.out.println("BEFORE TRANSACTION SERVICE inside service:");
        System.out.println("Investor = " +
                transaction.getInvestor().getUserId());

        System.out.println("Fund = " +
                transaction.getMutualFund().getFundId());



        transactionDBService.insertTransaction(transaction);

        System.out.println(
                "Transaction added successfully."
        );

     //   System.out.println("Transaction list: "+transactionList);
    }

    public Transaction searchTransaction(String transactionId)
            throws TransactionNotFoundException {

        Transaction transaction =
                transactionDBService
                        .getTransactionById(transactionId);

        if (transaction == null) {

            throw new TransactionNotFoundException(
                    "Transaction not found.");
        }

        return transaction;
    }

    public void removeTransaction(
            String transactionId) {
        Transaction transaction;
        try {
            transaction = searchTransaction(transactionId);
            System.out.println(transaction);
        } catch (TransactionNotFoundException e) {
            System.out.println(e.getMessage());
            return;
        }

        if (transaction != null) {

            transactionDBService.deleteTransaction(transactionId);

            System.out.println(
                    "Transaction removed successfully."
            );

        } else {

            System.out.println(
                    "Transaction not found."
            );
        }
    }

    public void viewAllTransactions() {

        List<Transaction> transactions =
                transactionDBService.getAllTransactions();


        if (transactions.isEmpty()) {

            System.out.println(
                    "No transactions available."
            );

            return;
        }

        transactions.forEach(
                System.out::println
        );
    }

    public Transaction getLatestTransaction(){

        return transactionDBService
                .getLatestTransaction();
    }

    public void displayLatestTransaction() {

        Transaction transaction =
                getLatestTransaction();

        if (transaction != null) {

            System.out.println(
                    "\nLatest Transaction"
            );

            System.out.println(
                    transaction
            );

        } else {

            System.out.println(
                    "No transactions available."
            );
        }
    }

    public double getTotalTransactionAmount() {

        return transactionDBService
                .getAllTransactions()
                .stream()
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public long getTransactionCount() {

        return transactionDBService
                .getAllTransactions()
                .size();
    }

    public List<Transaction> getTransactionsByAmount() {

        return transactionDBService
                .getAllTransactions()
                .stream()
                .sorted(
                        Comparator.comparingDouble(
                                Transaction::getAmount
                        )
                )
                .toList();
    }

//    public List<Transaction> getTransactionsByDate() {
//
//        return transactionList.stream()
//                .sorted(
//                        Comparator.comparing(
//                                Transaction::getTransactionDateTime
//                        )
//                )
//                .toList();
//    }


}