package com.chaoran.expensesTracker.expense;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record ExpenseRequest(
    @NotNull(message = "Amount is required")
    @Positive(message = "Amount must be positive")
    double amount,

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
