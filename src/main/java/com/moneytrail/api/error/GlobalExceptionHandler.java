package com.moneytrail.api.error;

import java.sql.SQLException;
import java.util.Set;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.moneytrail.api.distributionmethod.exception.InvalidDistributionMethodException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiError> handleNotFound(ResourceNotFoundException exception) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiError(HttpStatus.NOT_FOUND.value(), exception.getMessage()));
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<ApiError> handleDuplicate(DuplicateResourceException exception) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(HttpStatus.CONFLICT.value(), exception.getMessage()));
    }

    @ExceptionHandler(InvalidDistributionMethodException.class)
    public ResponseEntity<ApiError> handleInvalid(InvalidDistributionMethodException exception) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ApiError(HttpStatus.BAD_REQUEST.value(), exception.getMessage()));
    }

    // PostgreSQL SQLSTATE codes, class 23 (integrity constraint violation):
    // https://www.postgresql.org/docs/current/errcodes-appendix.html
    private static final String SQLSTATE_NOT_NULL_VIOLATION = "23502";
    private static final String SQLSTATE_CHECK_VIOLATION = "23514";
    private static final Set<String> SQLSTATES_INVALID_DATA = Set.of(SQLSTATE_NOT_NULL_VIOLATION, SQLSTATE_CHECK_VIOLATION);

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ApiError> handleDataIntegrityViolation(DataIntegrityViolationException exception) {
        String sqlState = findSqlState(exception);
        if (sqlState != null && SQLSTATES_INVALID_DATA.contains(sqlState)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiError(HttpStatus.BAD_REQUEST.value(), "The request violates a required data constraint"));
        }
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiError(HttpStatus.CONFLICT.value(), "A record with conflicting data already exists"));
    }

    private static String findSqlState(Throwable exception) {
        for (Throwable cause = exception; cause != null; cause = cause.getCause()) {
            if (cause instanceof SQLException sqlException) {
                return sqlException.getSQLState();
            }
        }
        return null;
    }
}
