package com.finlyst.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Transaction {
    private Long id;
    private Long userId;
    private BigDecimal amount;
    private String description;
    private String category;
    private String type; // INCOME or EXPENSE
    private String paymentType;
    private LocalDate date;
    
    // Constructors
    public Transaction() {}
    
    public Transaction(Long userId, BigDecimal amount, String description, 
                      String category, String type, String paymentType, LocalDate date) {
        this.userId = userId;
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.type = type;
        this.paymentType = paymentType;
        this.date = date;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
    
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}