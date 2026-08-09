package com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices;



import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.NAVHistoryMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.nav.NAVHistory;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.MyBatisUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.List;

public class NAVHistoryDBService {

    private final NAVHistoryMapper navHistoryMapper;

    public NAVHistoryDBService() {

        try (SqlSession session =
                     DBUtil.getSession()) {

            navHistoryMapper =
                    session.getMapper(NAVHistoryMapper.class);

        }
    }


    // =====================================================
    // INSERT NAV HISTORY
    // =====================================================

    public void insertNAVHistory(NAVHistory navHistory) {

        try (SqlSession session =
                     DBUtil.getSession()) {

            NAVHistoryMapper mapper =
                    session.getMapper(NAVHistoryMapper.class);

            mapper.insertNAVHistory(navHistory);

            session.commit();

            System.out.println(
                    "NAV history inserted successfully.");

        } catch (Exception e) {

            System.out.println(
                    "Failed to insert NAV history.");

            e.printStackTrace();
        }
    }


    // =====================================================
    // GET HISTORY BY FUND ID
    // =====================================================

    public List<NAVHistory> getNAVHistoryByFundId(
            String fundId) {

        try (SqlSession session =
                     DBUtil.getSession()) {

            NAVHistoryMapper mapper =
                    session.getMapper(NAVHistoryMapper.class);

            return mapper.getNAVHistoryByFundId(fundId);

        } catch (Exception e) {

            System.out.println(
                    "Failed to fetch NAV history.");

            e.printStackTrace();

            return List.of();
        }
    }


    // =====================================================
    // GET ALL NAV HISTORY
    // =====================================================

    public List<NAVHistory> getAllNAVHistory() {

        try (SqlSession session =
                     DBUtil.getSession()) {

            NAVHistoryMapper mapper =
                    session.getMapper(NAVHistoryMapper.class);

            return mapper.getAllNAVHistory();

        } catch (Exception e) {

            System.out.println(
                    "Failed to fetch NAV history.");

            e.printStackTrace();

            return List.of();
        }
    }
}