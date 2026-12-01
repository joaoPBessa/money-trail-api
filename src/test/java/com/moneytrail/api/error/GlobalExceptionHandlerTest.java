package com.moneytrail.api.error;

import static org.assertj.core.api.Assertions.assertThat;

import java.sql.SQLException;

import org.junit.jupiter.api.Test;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.moneytrail.api.distributionmethod.exception.InvalidDistributionMethodException;
import com.moneytrail.api.expensetype.exception.DuplicateExpenseTypeTitleException;
import com.moneytrail.api.expensetype.exception.ExpenseTypeNotFoundException;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void handleNotFound_returns404WithMessage_forAnyResourceNotFoundSubtype() {
        ResponseEntity<ApiError> response = handler.handleNotFound(new ExpenseTypeNotFoundException("not found"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.NOT_FOUND);
        assertThat(response.getBody()).isEqualTo(new ApiError(404, "not found"));
    }

    @Test
    void handleDuplicate_returns409WithMessage_forAnyDuplicateResourceSubtype() {
        ResponseEntity<ApiError> response = handler.handleDuplicate(new DuplicateExpenseTypeTitleException("duplicate"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody()).isEqualTo(new ApiError(409, "duplicate"));
    }

    @Test
    void handleInvalid_returns400WithMessage_forInvalidDistributionMethodException() {
        ResponseEntity<ApiError> response = handler.handleInvalid(new InvalidDistributionMethodException("invalid"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody()).isEqualTo(new ApiError(400, "invalid"));
    }

    @Test
    void handleDataIntegrityViolation_returns409_whenSqlStateIsUniqueViolation() {
        ResponseEntity<ApiError> response = handler.handleDataIntegrityViolation(
                new DataIntegrityViolationException("duplicate key value violates unique constraint",
                        new SQLException("duplicate key value violates unique constraint", "23505")));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody().status()).isEqualTo(409);
    }

    @Test
    void handleDataIntegrityViolation_returns409_whenSqlStateIsForeignKeyViolation() {
        ResponseEntity<ApiError> response = handler.handleDataIntegrityViolation(
                new DataIntegrityViolationException("update or delete violates foreign key constraint",
                        new SQLException("violates foreign key constraint", "23503")));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody().status()).isEqualTo(409);
    }

    @Test
    void handleDataIntegrityViolation_returns400_whenSqlStateIsNotNullViolation() {
        ResponseEntity<ApiError> response = handler.handleDataIntegrityViolation(
                new DataIntegrityViolationException("null value in column violates not-null constraint",
                        new SQLException("null value in column violates not-null constraint", "23502")));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().status()).isEqualTo(400);
    }

    @Test
    void handleDataIntegrityViolation_returns400_whenSqlStateIsCheckViolation() {
        ResponseEntity<ApiError> response = handler.handleDataIntegrityViolation(
                new DataIntegrityViolationException("new row violates check constraint",
                        new SQLException("new row violates check constraint", "23514")));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.BAD_REQUEST);
        assertThat(response.getBody().status()).isEqualTo(400);
    }

    @Test
    void handleDataIntegrityViolation_returns409_whenCauseHasNoSqlState() {
        ResponseEntity<ApiError> response = handler.handleDataIntegrityViolation(
                new DataIntegrityViolationException("duplicate key value violates unique constraint"));

        assertThat(response.getStatusCode()).isEqualTo(HttpStatus.CONFLICT);
        assertThat(response.getBody().status()).isEqualTo(409);
    }
}
