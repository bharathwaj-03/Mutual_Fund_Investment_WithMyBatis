package com.crimsonlogic.mutualfundinvestmentportfolio.pojo.interfaces;

import com.crimsonlogic.mutualfundinvestmentportfolio.exception.StringValidationException;

@FunctionalInterface
public interface StringValidation  {
    String validate(String str1) throws StringValidationException;
}
