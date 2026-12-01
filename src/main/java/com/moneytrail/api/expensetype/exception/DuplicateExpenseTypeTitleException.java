package com.moneytrail.api.expensetype.exception;

import com.moneytrail.api.error.DuplicateResourceException;

public class DuplicateExpenseTypeTitleException extends DuplicateResourceException {

    public DuplicateExpenseTypeTitleException(String message) {
        super(message);
    }
}
