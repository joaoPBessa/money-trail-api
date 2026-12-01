package com.moneytrail.api.distributionmethod.exception;

import com.moneytrail.api.error.DuplicateResourceException;

public class DuplicateDistributionMethodTitleException extends DuplicateResourceException {

    public DuplicateDistributionMethodTitleException(String message) {
        super(message);
    }
}
