package com.moneytrail.api.expensetype.exception;

import com.moneytrail.api.error.ResourceNotFoundException;

public class ExpenseTypeNotFoundException extends ResourceNotFoundException {

    public ExpenseTypeNotFoundException(String message) {
        super(message);
    }
}
