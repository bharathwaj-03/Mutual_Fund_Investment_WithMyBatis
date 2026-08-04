package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.TransactionMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class TransactionDBService {

    public void insertTransaction(
            Transaction transaction){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(TransactionMapper.class)
                    .insertTransaction(transaction);

            session.commit();
        }
    }

    public void updateTransaction(
            Transaction transaction){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(TransactionMapper.class)
                    .updateTransaction(transaction);

            session.commit();
        }
    }

    public void deleteTransaction(
            String transactionId){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(TransactionMapper.class)
                    .deleteTransaction(transactionId);

            session.commit();
        }
    }

    public Transaction getTransactionById(
            String transactionId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(TransactionMapper.class)
                    .getTransactionById(transactionId);
        }
    }

    public List<Transaction> getTransactionsByUserId(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(TransactionMapper.class)
                    .getTransactionsByUserId(userId);
        }
    }

    public Transaction getLatestTransaction(){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(TransactionMapper.class)
                    .getLatestTransaction();
        }
    }

    public List<Transaction> getAllTransactions(){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(TransactionMapper.class)
                    .getAllTransactions();
        }
    }
}