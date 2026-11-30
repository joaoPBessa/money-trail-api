package com.moneytrail.api.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.moneytrail.api.distributionmethod.exception.DistributionMethodNotFoundException;
import com.moneytrail.api.distributionmethod.exception.DuplicateDistributionMethodTitleException;
import com.moneytrail.api.distributionmethod.exception.InvalidDistributionMethodException;
import com.moneytrail.api.expensetype.exception.DuplicateExpenseTypeTitleException;
import com.moneytrail.api.expensetype.exception.ExpenseTypeNotFoundException;
import com.moneytrail.api.revenuetype.exception.DuplicateRevenueTypeNameException;
import com.moneytrail.api.revenuetype.exception.RevenueTypeNotFoundException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DistributionMethodNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(DistributionMethodNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(HttpStatus.NOT_FOUND.value(), exception.getMessage()));
    }

    @ExceptionHandler(DuplicateDistributionMethodTitleException.class)
    public ResponseEntity<ApiError> handleDuplicate(DuplicateDistributionMethodTitleException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(HttpStatus.CONFLICT.value(), exception.getMessage()));
    }

    @ExceptionHandler(InvalidDistributionMethodException.class)
    public ResponseEntity<ApiError> handleInvalid(InvalidDistributionMethodException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiError(HttpStatus.BAD_REQUEST.value(), exception.getMessage()));
    }

    @ExceptionHandler(RevenueTypeNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(RevenueTypeNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(HttpStatus.NOT_FOUND.value(), exception.getMessage()));
    }

    @ExceptionHandler(DuplicateRevenueTypeNameException.class)
    public ResponseEntity<ApiError> handleDuplicate(DuplicateRevenueTypeNameException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(HttpStatus.CONFLICT.value(), exception.getMessage()));
    }

    @ExceptionHandler(ExpenseTypeNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ExpenseTypeNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(HttpStatus.NOT_FOUND.value(), exception.getMessage()));
    }

    @ExceptionHandler(DuplicateExpenseTypeTitleException.class)
    public ResponseEntity<ApiError> handleDuplicate(DuplicateExpenseTypeTitleException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(HttpStatus.CONFLICT.value(), exception.getMessage()));
    }
}
