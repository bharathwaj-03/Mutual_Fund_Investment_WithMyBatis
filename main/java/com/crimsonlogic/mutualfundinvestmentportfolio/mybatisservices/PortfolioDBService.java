package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.PortfolioMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class PortfolioDBService {

    public void insertPortfolio(Portfolio portfolio) {

        System.out.println(
                "INSERTING PORTFOLIO: into DB " + portfolio
        );

        try (SqlSession session = DBUtil.getSession()) {

            session.getMapper(PortfolioMapper.class)
                    .insertPortfolio(portfolio);

            session.commit();

            System.out.println(
                    "PORTFOLIO COMMIT SUCCESS"
            );
        }
    }

    public void updatePortfolio(
            Portfolio portfolio){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(
                            PortfolioMapper.class)
                    .updatePortfolio(portfolio);

            session.commit();
        }
    }

    public Portfolio getPortfolioById(
            String portfolioId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(
                            PortfolioMapper.class)
                    .getPortfolioById(
                            portfolioId);
        }
    }

    public Portfolio getPortfolioByUserId(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(
                            PortfolioMapper.class)
                    .getPortfolioByUserId(
                            userId);
        }
    }

    public List<Portfolio> getAllPortfolios(){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(
                            PortfolioMapper.class)
                    .getAllPortfolios();
        }
    }

    public void deletePortfolio(
            String portfolioId){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(
                            PortfolioMapper.class)
                    .deletePortfolio(
                            portfolioId);

            session.commit();
        }
    }
}