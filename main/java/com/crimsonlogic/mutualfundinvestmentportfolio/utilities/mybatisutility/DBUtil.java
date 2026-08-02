package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility;

import org.apache.ibatis.session.SqlSession;

public class DBUtil {

    public static SqlSession getSession() {

        return MyBatisUtil
                .getFactory()
                .openSession(true);
    }
}