package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.RedemptionMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.financeactivity.Redemption;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class RedemptionDBService {

    public void insertRedemption(
            Redemption redemption) {

        try (SqlSession session = DBUtil.getSession()) {

            RedemptionMapper mapper =
                    session.getMapper(RedemptionMapper.class);

            mapper.insertRedemption(redemption);

            session.commit();
        }
    }


    public Redemption getRedemptionById(
            String redemptionId) {

        try (SqlSession session = DBUtil.getSession()) {

            RedemptionMapper mapper =
                    session.getMapper(RedemptionMapper.class);

            return mapper.getRedemptionById(redemptionId);
        }
    }


    public List<Redemption> getRedemptionsByUser(
            String userId) {

        try (SqlSession session = DBUtil.getSession()) {

            RedemptionMapper mapper =
                    session.getMapper(RedemptionMapper.class);

            return mapper.getRedemptionsByUser(userId);
        }
    }


    public List<Redemption> getAllRedemptions() {

        try (SqlSession session = DBUtil.getSession()) {

            RedemptionMapper mapper =
                    session.getMapper(RedemptionMapper.class);

            return mapper.getAllRedemptions();
        }
    }
}