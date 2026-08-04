package com.crimsonlogic.mutualfundinvestmentportfolio.mapper;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.portfolio.Portfolio;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface PortfolioMapper {

    void insertPortfolio(
            Portfolio portfolio);

    void updatePortfolio(
            Portfolio portfolio);

    void deletePortfolio(
            @Param("portfolioId")
            String portfolioId);

    Portfolio getPortfolioById(
            @Param("portfolioId")
            String portfolioId);

    Portfolio getPortfolioByUserId(
            @Param("userId")
            String userId);

    List<Portfolio> getAllPortfolios();
}