package com.chaoran.expensesTracker.expense;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Expense{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(precision = 12, scale = 2)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Column(nullable = false, length = 100)
    private String merchant;

    @Enumerated(EnumType.STRING)
    private PaymentMethod paymentMethod;

    @Column(length = 255)
    private String note;

    @Column(name = "expense_date", nullable = false)
    private LocalDate date;

    protected Expense() {}

    public Expense(BigDecimal amount, String merchant, Category category, PaymentMethod paymentMethod, String note, LocalDate date){
        this.amount = amount;
        this.category = category;
        this.merchant = merchant;
        this.paymentMethod = paymentMethod;
        this.note = note;
        this.date = date;
    }

    public Long getId(){
        return this.id;
    }

    public BigDecimal getAmount(){
        return this.amount;
    }

    public Category getCategory(){
        return this.category;
    }

    public String getMerchant(){
        return this.merchant;
    }

    public PaymentMethod getPaymentMethod(){
        return this.paymentMethod;
    }

    public String getNote(){
        return this.note;
    }

    public LocalDate getDate(){
        return this.date;
    }

}