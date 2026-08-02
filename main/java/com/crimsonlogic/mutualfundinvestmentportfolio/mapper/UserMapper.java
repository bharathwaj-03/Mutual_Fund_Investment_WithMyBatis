package com.crimsonlogic.mutualfundinvestmentportfolio.mapper;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {

    void insertUser(User user);

//    User authenticateUser(
//            @Param("userId") String userId,
//            @Param("password") String password,
//            @Param("role") String role
//    );

    User getUserById(
            @Param("userId") String userId);

}