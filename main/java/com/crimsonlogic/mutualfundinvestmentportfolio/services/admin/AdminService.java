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
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.AdminDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.mybatisservices.UserDBService;
import com.crimsonlogic.mutualfundinvestmentportfolio.utilities.security.PasswordUtil;

import java.util.HashMap;
import java.util.Map;

public class AdminService {


    private final InvestorService investorService;

    private final MutualFundService mutualFundService;

    private final PortfolioService portfolioService;

    private final TransactionService transactionService;
//    private final Map<String, Admin> adminMap =
//            new HashMap<>();

    private final UserDBService userDBService =
            new UserDBService();

    private final AdminDBService adminDBService =
            new AdminDBService();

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
            String password){

        Admin admin =
                adminDBService
                        .getAdminByUserId(
                                userId);

        if(admin == null){

            System.out.println("Admin not found.");

            return false;
        }

        if(!PasswordUtil.verifyPassword(
                password,
                admin.getPassword())){

            System.out.println("Incorrect Password.");

            return false;
        }

        System.out.println(
                "\nWelcome Admin "
                        + admin.getName());

        return true;
    }


    private void initializeAdmins() {

        createAdmin(
                "ADM001",
                "Deepak",
                "deep@37",
                "A001");

        createAdmin(
                "ADM002",
                "Rahul",
                "rahul@37",
                "A002");

        createAdmin(
                "ADM003",
                "Manager",
                "manager@37",
                "A003");
    }


            private void createAdmin(
                    String userId,
            String name,
            String password,
            String adminCode){

                if(userDBService.getUserById(userId)!=null){

                    return;
                }

        Admin admin=new Admin();

        admin.setUserId(userId);

        admin.setName(name);

                admin.setPassword(
                        PasswordUtil.hashPassword(
                                password));

        admin.setEmail(name.toLowerCase()+"@gmail.com");

        admin.setPhoneNumber("9999999999");

        admin.setUserRole("ADMIN");

        admin.setAdminCode(adminCode);

        admin.setCreatedDate(DateUtil.getCurrentDate());

                userDBService.insertUser(admin);

                adminDBService.insertAdmin(admin);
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