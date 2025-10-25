package com.finlyst.model;

import java.math.BigDecimal;

public class Budget {
    private Long id;
    private Long userId;
    private String category;
    private BigDecimal amount;
    private String monthYear;
    
    // Constructors, Getters and Setters
    public Budget() {}
    
    public Budget(Long userId, String category, BigDecimal amount, String monthYear) {
        this.userId = userId;
        this.category = category;
        this.amount = amount;
        this.monthYear = monthYear;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public String getMonthYear() { return monthYear; }
    public void setMonthYear(String monthYear) { this.monthYear = monthYear; }
}