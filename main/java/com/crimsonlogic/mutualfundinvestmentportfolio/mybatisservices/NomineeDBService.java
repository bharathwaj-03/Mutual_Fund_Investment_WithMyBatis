package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;

import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.NomineeMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Nominee;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

public class NomineeDBService {

    public void insertNominee(Nominee nominee) {

        try (SqlSession session = DBUtil.getSession()) {

            session.getMapper(NomineeMapper.class)
                    .insertNominee(nominee);

            session.commit();
        }
    }

    public Nominee getNomineeById(String nomineeId) {

        try (SqlSession session = DBUtil.getSession()) {

            return session.getMapper(NomineeMapper.class)
                    .getNomineeById(nomineeId);
        }
    }

    public void updateNominee(Nominee nominee) {

        try (SqlSession session = DBUtil.getSession()) {

            session.getMapper(NomineeMapper.class)
                    .updateNominee(nominee);

            session.commit();
        }
    }

    public void deleteNominee(String nomineeId) {

        try (SqlSession session = DBUtil.getSession()) {

            session.getMapper(NomineeMapper.class)
                    .deleteNominee(nomineeId);

            session.commit();
        }
    }
}