package com.crimsonlogic.mutualfundinvestmentportfolio.services.transaction;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.TransactionNotFoundException;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.PriorityQueue;

public class TransactionService {

    private final List<Transaction> transactionList =
            new ArrayList<>();

    private final PriorityQueue<Transaction> transactionQueue =
            new PriorityQueue<>(
                    Comparator.comparing(
                            Transaction::getTransactionDateTime
                    ).reversed()
            );

    public void addTransaction(
            Transaction transaction) {

        transactionList.add(transaction);

        transactionQueue.offer(transaction);

        System.out.println(
                "Transaction added successfully."
        );

        System.out.println("Transaction list: "+transactionList);
    }

    public Transaction searchTransaction(String transactionId)
            throws TransactionNotFoundException {

        for (Transaction transaction : transactionList) {

            if (transaction.getTransactionId() == transactionId) {
                return transaction;
            }
        }

        throw new TransactionNotFoundException(
                "Transaction with ID " + transactionId + " not found.");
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

            transactionList.remove(transaction);

            transactionQueue.remove(transaction);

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

        if (transactionList.isEmpty()) {

            System.out.println(
                    "No transactions available."
            );

            return;
        }

        transactionList.forEach(
                System.out::println
        );
    }

    public Transaction getLatestTransaction() {

        return transactionQueue.peek();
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

        return transactionList.stream()
                .mapToDouble(
                        Transaction::getAmount
                )
                .sum();
    }

    public long getTransactionCount() {

        return transactionList.size();
    }

    public List<Transaction> getTransactionsByAmount() {

        return transactionList.stream()
                .sorted(
                        Comparator.comparingDouble(
                                Transaction::getAmount
                        )
                )
                .toList();
    }

    public List<Transaction> getTransactionsByDate() {

        return transactionList.stream()
                .sorted(
                        Comparator.comparing(
                                Transaction::getTransactionDateTime
                        )
                )
                .toList();
    }

    public List<Transaction> getTransactionList() {
        return transactionList;
    }

    public PriorityQueue<Transaction> getTransactionQueue() {
        return transactionQueue;
    }
}