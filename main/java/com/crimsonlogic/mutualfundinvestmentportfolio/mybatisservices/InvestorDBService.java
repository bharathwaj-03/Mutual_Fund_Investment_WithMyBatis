package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.InvestorMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Investor;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class InvestorDBService {

    public void insertInvestor(
            Investor investor){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(InvestorMapper.class)
                    .insertInvestor(investor);

            session.commit();
        }
    }

    public Investor getInvestorByUserId(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(InvestorMapper.class)
                    .getInvestorByUserId(userId);
        }
    }

//    public Investor authenticateInvestor(
//            String userId) {
//
//        try (SqlSession session = DBUtil.getSession()) {
//
//            return session.getMapper(InvestorMapper.class)
//                    .authenticateInvestor(userId);
//        }
//    }

    public List<Investor> getAllInvestors(){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(InvestorMapper.class)
                    .getAllInvestors();
        }
    }

    public void updateInvestor(
            Investor investor){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(InvestorMapper.class)
                    .updateInvestor(investor);

            session.commit();
        }
    }

    public void deleteInvestor(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(InvestorMapper.class)
                    .deleteInvestor(userId);

            session.commit();
        }
    }

    public void updateInvestorPassword(Investor investor) {

        try (SqlSession session = DBUtil.getSession()) {

            session.getMapper(InvestorMapper.class)
                    .updateInvestorPassword(investor);

            session.commit();
        }
    }
    public void updateInvestorRiskProfile(
            String userId,
            String riskProfile) {

        try (SqlSession session = DBUtil.getSession()) {

            session.getMapper(InvestorMapper.class)
                    .updateInvestorRiskProfile(
                            userId,
                            riskProfile
                    );

            session.commit();
        }
    }
}