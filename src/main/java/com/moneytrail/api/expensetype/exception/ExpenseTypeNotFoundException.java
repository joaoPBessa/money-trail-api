package com.moneytrail.api.expensetype.exception;

public class ExpenseTypeNotFoundException extends RuntimeException {

    public ExpenseTypeNotFoundException(String message) {
        super(message);
    }
}
