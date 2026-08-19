package com.chaoran.expensesTracker.expense;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ExpenseService {
    public List<ExpenseResponse> getAllExpenses(){
        return List.of(
            new ExpenseResponse(1L, 20.00, "Bestbuy", Category.SHOPPING, PaymentMethod.CARD, "this is a gift", LocalDate.of(2026,8,18))
        );
    }

    public ExpenseResponse create(ExpenseRequest request){
        return new ExpenseResponse(
            99L,
            request.amount(),
            request.merchant(),
            request.category(),
            request.paymentMethod(),
            request.note(),
            request.date()
        );
    }
}
