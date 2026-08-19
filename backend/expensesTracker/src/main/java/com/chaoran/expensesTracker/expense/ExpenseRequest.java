package com.chaoran.expensesTracker.expense;
import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record ExpenseRequest(
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    BigDecimal amount,

    @NotBlank(message = "Merchant is required")
    String merchant,

    @NotNull
    Category category,

    @NotNull
    PaymentMethod paymentMethod,

    String note,

    @NotNull
    LocalDate date

){

}
