package com.crimsonlogic.mutualfundinvestmentportfolio.services.payment;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.PaymentFailedException;
import com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces.Payable;

public class PaymentService {

    public boolean processPayment(
            Payable paymentMethod,
            double amount) {

        if (amount <= 0) {

            try{
                throw new PaymentFailedException("Invalid payment amount");
            }catch (Exception e){
                System.out.println(e.getMessage());
            }





            return false;
        }

        paymentMethod.processPayment(
                amount);

        return true;
    }

    public void generateReceipt(
            double amount,
            String paymentType) {

        System.out.println(
                "\n===== PAYMENT RECEIPT =====");

        System.out.println(
                "Payment Mode : "
                        + paymentType);

        System.out.println(
                "Amount : "
                        + amount);

        System.out.println(
                "Status : SUCCESS");
    }

    public boolean validatePayment(
            double amount) {

        return amount > 0;
    }
}