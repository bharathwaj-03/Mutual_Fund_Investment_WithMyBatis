package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.UserDataValidationException;

//validate all the user entered data includes name,phoneNum,email,pancard, upiID etc.

@FunctionalInterface
public interface UserDataValidation  {
    String validate(String str1) throws UserDataValidationException;
}
