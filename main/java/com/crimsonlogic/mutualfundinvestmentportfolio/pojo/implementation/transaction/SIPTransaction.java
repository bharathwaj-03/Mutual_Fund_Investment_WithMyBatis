package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.implementation.transaction;

import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.abstraction.Transaction;

public class SIPTransaction extends Transaction {

    @Override
    public void executeTransaction() {

        System.out.println(
                "SIP Transaction Executed Successfully");
    }



}