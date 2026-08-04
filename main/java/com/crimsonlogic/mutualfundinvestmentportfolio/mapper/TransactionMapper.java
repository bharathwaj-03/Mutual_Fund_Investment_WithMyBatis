package com.crimsonlogic.mutualfundinvestmentportfolio.mapper;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface TransactionMapper {

    void insertTransaction(
            Transaction transaction);

    Transaction getTransactionById(
            @Param("transactionId")
            String transactionId);

    List<Transaction> getTransactionsByUser(
            @Param("userId")
            String userId);

    List<Transaction> getAllTransactions();

    void updateTransaction(Transaction transaction);

    void deleteTransaction(String transactionId);

    List<Transaction> getTransactionsByUserId(String userId);

    Transaction getLatestTransaction();
}