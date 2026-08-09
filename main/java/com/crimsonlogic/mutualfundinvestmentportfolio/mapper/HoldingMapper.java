package com.crimsonlogic.mutualfundinvestmentportfolio.mapper;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Holding;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface HoldingMapper {

    void insertHolding(Holding holding);

    void updateHolding(Holding holding);

    void deleteHolding(
            @Param("holdingId")
            String holdingId);

    Holding getHoldingById(
            @Param("holdingId")
            String holdingId);

    List<Holding> getHoldingsByPortfolio(
            @Param("portfolioId")
            String portfolioId);

    Holding getHoldingByPortfolioAndFund(
            @Param("portfolioId")
            String portfolioId,

            @Param("fundId")
            String fundId);

    List<Holding> getAllHoldings();


}