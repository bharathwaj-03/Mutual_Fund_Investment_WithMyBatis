package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.SIPMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.SIP;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class SIPDBService {

    public void insertSIP(
            SIP sip){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(SIPMapper.class)
                    .insertSIP(sip);

            session.commit();
        }
    }

    public void updateSIP(
            SIP sip){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(SIPMapper.class)
                    .updateSIP(sip);

            session.commit();
        }
    }

    public void deleteSIP(
            String sipId){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(SIPMapper.class)
                    .deleteSIP(sipId);

            session.commit();
        }
    }

    public SIP getSIPById(
            String sipId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(SIPMapper.class)
                    .getSIPById(sipId);
        }
    }

    public List<SIP> getSIPsByUserId(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(SIPMapper.class)
                    .getSIPsByUserId(userId);
        }
    }

    public List<SIP> getAllSIPs(){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(SIPMapper.class)
                    .getAllSIPs();
        }
    }
}