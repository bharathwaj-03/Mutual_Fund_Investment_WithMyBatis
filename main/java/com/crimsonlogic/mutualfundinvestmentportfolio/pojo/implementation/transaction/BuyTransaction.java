package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;

public class BuyTransaction extends Transaction {

    @Override
    public void executeTransaction() {

        System.out.println(
                "Buy Transaction Executed Successfully");
    }


}