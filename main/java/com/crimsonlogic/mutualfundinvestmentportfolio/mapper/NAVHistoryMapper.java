package com.crimsonlogic.mutualfundinvestmentportfolio.mapper;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.nav.NAVHistory;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface NAVHistoryMapper {

    void insertNAVHistory(NAVHistory navHistory);

    List<NAVHistory> getNAVHistoryByFund(
            @Param("fundId") String fundId);
    List<NAVHistory> getNAVHistoryByFundId(String fundId);

    List<NAVHistory> getAllNAVHistory();
}