package com.moneytrail.api.revenuetype.exception;

import com.moneytrail.api.error.DuplicateResourceException;

public class DuplicateRevenueTypeNameException extends DuplicateResourceException {

    public DuplicateRevenueTypeNameException(String message) {
        super(message);
    }
}
