package com.moneytrail.api.expensetype.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record ExpenseTypeRequest(
        @NotBlank @Size(max = 100) String title,
        @Size(max = 500) String description,
        @NotBlank @Pattern(regexp = "^#[0-9A-Fa-f]{6}$") String color) {

    public ExpenseTypeRequest {
        title = title == null ? null : title.trim();
        color = color == null ? null : color.trim();
        if (description != null) {
            description = description.trim();
            if (description.isEmpty()) {
                description = null;
            }
        }
    }
}
