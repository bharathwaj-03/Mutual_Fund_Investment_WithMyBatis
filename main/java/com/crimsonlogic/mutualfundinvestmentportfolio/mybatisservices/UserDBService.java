package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.UserMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.User;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

public class UserDBService {

    public void insertUser(User user){

        try(SqlSession session =
                    DBUtil.getSession()){

            UserMapper mapper =
                    session.getMapper(UserMapper.class);

            mapper.insertUser(user);

            session.commit();
        }
    }

    public User getUserById(String userId){

        try(SqlSession session =
                    DBUtil.getSession()){

            return session.getMapper(UserMapper.class)
                    .getUserById(userId);
        }
    }
}