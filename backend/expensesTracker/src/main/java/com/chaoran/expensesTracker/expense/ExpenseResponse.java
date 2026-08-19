package com.chaoran.expensesTracker.expense;
import java.time.LocalDate;


public record ExpenseResponse (
    Long id,
    double amount,
    String merchant,
    Category category,
    PaymentMethod paymentMethod,
    String note,
    LocalDate date
){}
