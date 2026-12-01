package com.moneytrail.api.expensetype.dto;

import java.time.Instant;
import java.util.UUID;

import com.moneytrail.api.expensetype.ExpenseType;

public record ExpenseTypeResponse(
        UUID id, String title, String description, String color, Instant createdAt, Instant updatedAt) {

    public static ExpenseTypeResponse from(ExpenseType expenseType) {
        return new ExpenseTypeResponse(
                expenseType.getId(),
                expenseType.getTitle(),
                expenseType.getDescription(),
                expenseType.getColor(),
                expenseType.getCreatedAt(),
                expenseType.getUpdatedAt());
    }
}
