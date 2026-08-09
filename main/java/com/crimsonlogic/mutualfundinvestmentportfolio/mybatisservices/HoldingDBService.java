package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.HoldingMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class HoldingDBService {

    public void insertHolding(Holding holding){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(HoldingMapper.class)
                    .insertHolding(holding);

            session.commit();
        }
    }

    public void updateHolding(Holding holding){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(HoldingMapper.class)
                    .updateHolding(holding);

            session.commit();
        }
    }

    public Holding getHoldingById(String holdingId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(HoldingMapper.class)
                    .getHoldingById(holdingId);
        }
    }

    public Holding getHoldingByPortfolioAndFund(
            String portfolioId,
            String fundId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(HoldingMapper.class)
                    .getHoldingByPortfolioAndFund(
                            portfolioId,
                            fundId);
        }
    }

    public List<Holding> getHoldingsByPortfolio(
            String portfolioId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(HoldingMapper.class)
                    .getHoldingsByPortfolio(
                            portfolioId);
        }
    }

    public void deleteHolding(String holdingId){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(HoldingMapper.class)
                    .deleteHolding(holdingId);

            session.commit();
        }
    }

    public List<Holding> getAllHoldings() {

        try (SqlSession session =
                     DBUtil.getSession()) {

            return session.getMapper(HoldingMapper.class)
                    .getAllHoldings();
        }
    }
}