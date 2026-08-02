package com.crimsonlogic.mutualfundinvestmentportfolio.services.admin;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.User;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.user.Admin;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.investor.InvestorService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.mutualfund.MutualFundService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.portfolio.PortfolioService;
import com.crimsonlogic.mutualfundinvestmentportfolio.services.transaction.TransactionService;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.DateUtil;
import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.AdminMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.mapper.UserMapper;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.mybatisutility.DBUtil;
import org.apache.ibatis.session.SqlSession;

import java.util.HashMap;
import java.util.Map;

public class AdminService {


    private final InvestorService investorService;

    private final MutualFundService mutualFundService;

    private final PortfolioService portfolioService;

    private final TransactionService transactionService;
    private final Map<String, Admin> adminMap =
            new HashMap<>();

    public AdminService(
            InvestorService investorService,
            MutualFundService mutualFundService,
            PortfolioService portfolioService,
            TransactionService transactionService) {

        this.investorService = investorService;
        this.mutualFundService = mutualFundService;
        this.portfolioService = portfolioService;
        this.transactionService = transactionService;
        initializeAdmins();


    }
    public boolean authenticateAdmin(
            String userId,
            String password) {

        try (SqlSession session =
                     DBUtil.getSession()) {

            AdminMapper adminMapper =
                    session.getMapper(AdminMapper.class);

            Admin admin =
                    adminMapper.authenticateAdmin(
                            userId,
                            password,"ADMIN");


            if (admin == null) {

                System.out.println("Invalid User ID or Password.");

                return false;
            }

            System.out.println("\nWelcome Admin "
                    + admin.getName());

            return true;
        }
    }
//    private void initializeAdmins() {
//
//        Admin admin1 =
//                new Admin(
//                        "ADM001",
//                        "Deepak",
//                        "deepak@gmail.com",
//                        "9009009001",
//                        40,
//                        "deep@37",
//                        "*123#ADM");
//        Admin admin2 =
//                new Admin(
//                        "ADM002",
//                        "Deepak",
//                        "deepak@gmail.com",
//                        "9009009001",
//                        40,
//                        "deep@37",
//                        "*123#ADM");
//
//        Admin admin3 =
//                new Admin(
//                        "ADM003",
//                        "Deepak",
//                        "deepak@gmail.com",
//                        "9009009001",
//                        40,
//                        "deep@37",
//                        "*123#ADM");
//
//
//
//        adminMap.put(
//                admin1.getUserId(),
//                admin1);
//        adminMap.put(
//                admin2.getUserId(),
//                admin2);
//        adminMap.put(
//                admin3.getUserId(),
//                admin3);
//
//
//        System.out.println("Admin created");
//        System.out.println(adminMap.get("deep@37"));
//    }

    private void initializeAdmins() {

        try(SqlSession session =
                    DBUtil.getSession()) {

            UserMapper userMapper =
                    session.getMapper(UserMapper.class);

            AdminMapper adminMapper =
                    session.getMapper(AdminMapper.class);

            createAdmin(
                    userMapper,
                    adminMapper,
                    "ADM001",
                    "Deepak",
                    "deep@37",
                    "A001");

            createAdmin(
                    userMapper,
                    adminMapper,
                    "ADM002",
                    "Rahul",
                    "rahul@37",
                    "A002");

            createAdmin(
                    userMapper,
                    adminMapper,
                    "ADM003",
                    "Manager",
                    "manager@37",
                    "A003");

        }
    }

    private void createAdmin(
            UserMapper userMapper,
            AdminMapper adminMapper,
            String userId,
            String name,
            String password,
            String adminCode){

        if(userMapper.getUserById(userId)!=null){

            return;
        }

        Admin admin=new Admin();

        admin.setUserId(userId);

        admin.setName(name);

        admin.setPassword(password);

        admin.setEmail(name.toLowerCase()+"@gmail.com");

        admin.setPhoneNumber("9999999999");

        admin.setUserRole("ADMIN");

        admin.setAdminCode(adminCode);

        admin.setCreatedDate(DateUtil.getCurrentDate());

        userMapper.insertUser(admin);

        adminMapper.insertAdmin(admin);
    }

    public void viewAllInvestors() {

        System.out.println("\n===== ALL INVESTORS =====");

        investorService.viewAllInvestors();
    }

    public void viewAllFunds() {

        System.out.println("\n===== ALL MUTUAL FUNDS =====");

        mutualFundService.viewAllFunds();
    }

    public void viewAllPortfolios() {

        System.out.println("\n===== ALL PORTFOLIOS =====");

        portfolioService.getPortfolioMap()
                .values()
                .forEach(System.out::println);
    }

    public void viewAllTransactions() {

        System.out.println("\n===== ALL TRANSACTIONS =====");

        transactionService.viewAllTransactions();
    }


}