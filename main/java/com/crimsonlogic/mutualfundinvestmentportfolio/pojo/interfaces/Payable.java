package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces;


public interface Payable {

    //helps to implement various payment methods
    void processPayment(double amount);

}