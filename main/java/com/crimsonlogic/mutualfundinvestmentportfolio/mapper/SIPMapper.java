package com.crimsonlogic.mutualfundinvestmentportfolio.mapper;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface SIPMapper {

    void insertSIP(SIP sip);

    void updateSIP(SIP sip);

    void deleteSIP(
            @Param("sipId")
            String sipId);

    SIP getSIPById(
            @Param("sipId")
            String sipId);

    List<SIP> getSIPsByUser(
            @Param("userId")
            String userId);

    List<SIP> getAllSIPs();

    List<SIP> getSIPsByUserId(String userId);
}