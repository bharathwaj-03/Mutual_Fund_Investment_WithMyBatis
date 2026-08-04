package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.AdminMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Admin;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

public class AdminDBService {

    public void insertAdmin(Admin admin){

        try(SqlSession session =
                    DBUtil.getSession()){

            session.getMapper(AdminMapper.class)
                    .insertAdmin(admin);

            session.commit();
        }
    }

    public Admin getAdminByUserId(
            String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(AdminMapper.class)
                    .getAdminByUserId(userId);
        }
    }

    public Admin authenticateAdmin(
            String userId){

        return getAdminByUserId(userId);
    }
}