package com.moneytrail.api.expensetype.exception;

public class DuplicateExpenseTypeTitleException extends RuntimeException {

    public DuplicateExpenseTypeTitleException(String message) {
        super(message);
    }
}
