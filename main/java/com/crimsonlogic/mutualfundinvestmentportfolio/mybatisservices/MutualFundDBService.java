package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.MutualFundMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.MutualFund;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class MutualFundDBService {

    public void insertFund(MutualFund fund) {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            mapper.insertFund(fund);

            session.commit();
        }
    }

    public void updateFund(MutualFund fund) {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            mapper.updateFund(fund);

            session.commit();
        }
    }

    public void deleteFund(String fundId) {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            mapper.deleteFund(fundId);

            session.commit();
        }
    }

    public MutualFund getFundById(String fundId) {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            return mapper.getFundById(fundId);
        }
    }

    public MutualFund getFundByName(String fundName) {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            return mapper.getFundByName(fundName);
        }
    }

    public List<MutualFund> getFundsByCategory(String category) {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            return mapper.getFundsByCategory(category);
        }
    }

    public List<MutualFund> getAllFunds() {

        try (SqlSession session = DBUtil.getSession()) {

            MutualFundMapper mapper =
                    session.getMapper(MutualFundMapper.class);

            return mapper.getAllFunds();
        }
    }
}