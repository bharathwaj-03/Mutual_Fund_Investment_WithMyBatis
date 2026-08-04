package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.InvestmentMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Investment;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class InvestmentDBService {

    public void insertInvestment(
            Investment investment){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(
                            InvestmentMapper.class)
                    .insertInvestment(
                            investment);

            session.commit();
        }
    }

    public void updateInvestment(
            Investment investment){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(
                            InvestmentMapper.class)
                    .updateInvestment(
                            investment);

            session.commit();
        }
    }

    public Investment getInvestmentById(
            String investmentId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(
                            InvestmentMapper.class)
                    .getInvestmentById(
                            investmentId);
        }
    }

    public List<Investment> getInvestmentsByUser(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(
                            InvestmentMapper.class)
                    .getInvestmentsByUser(
                            userId);
        }
    }

    public List<Investment> getAllInvestments(){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(
                            InvestmentMapper.class)
                    .getAllInvestments();
        }
    }
}