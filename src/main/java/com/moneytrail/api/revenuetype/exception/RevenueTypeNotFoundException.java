package com.moneytrail.api.revenuetype.exception;

import com.moneytrail.api.error.ResourceNotFoundException;

public class RevenueTypeNotFoundException extends ResourceNotFoundException {

    public RevenueTypeNotFoundException(String message) {
        super(message);
    }
}
