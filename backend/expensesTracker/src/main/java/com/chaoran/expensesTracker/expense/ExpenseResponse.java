package com.chaoran.expensesTracker.expense;
import java.math.BigDecimal;
import java.time.LocalDate;


public record ExpenseResponse (
    Long id,
    BigDecimal amount,
    String merchant,
    Category category,
    PaymentMethod paymentMethod,
    String note,
    LocalDate date
){}
