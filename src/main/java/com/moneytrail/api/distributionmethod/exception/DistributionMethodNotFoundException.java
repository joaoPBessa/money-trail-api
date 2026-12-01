package com.moneytrail.api.distributionmethod.exception;

import com.moneytrail.api.error.ResourceNotFoundException;

public class DistributionMethodNotFoundException extends ResourceNotFoundException {

    public DistributionMethodNotFoundException(String message) {
        super(message);
    }
}
