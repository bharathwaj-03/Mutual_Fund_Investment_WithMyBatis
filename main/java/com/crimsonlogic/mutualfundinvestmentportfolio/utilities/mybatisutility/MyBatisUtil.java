package com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility;

import java.io.Reader;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class MyBatisUtil {

    private static SqlSessionFactory factory;

    static {

        try {

            Reader reader =
                    Resources.getResourceAsReader("mybatis-config.xml");

            factory =
                    new SqlSessionFactoryBuilder().build(reader);

            System.out.println("MyBatis Initialized Successfully.");

        } catch (Exception e) {

            throw new RuntimeException(
                    "Failed to initialize MyBatis",
                    e);
        }
    }
    public static SqlSessionFactory getFactory(){return factory;}


}
