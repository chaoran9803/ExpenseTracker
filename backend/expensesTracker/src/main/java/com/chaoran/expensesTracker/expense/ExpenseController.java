package com.chaoran.expensesTracker.expense;

import java.time.LocalDate;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/expenses")
public class ExpenseController {

    @GetMapping
    public List<ExpenseResponse> getAllExpenses(){
        return List.of(
            new ExpenseResponse(1L, 20.00, "Bestbuy", Category.SHOPPING, PaymentMethod.MASTERCARD, "this is a gift", LocalDate.of(2026,8,18))
        );
    }
}
