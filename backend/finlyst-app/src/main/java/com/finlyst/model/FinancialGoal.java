package com.finlyst.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class FinancialGoal {
    private Long id;
    private Long userId;
    private String goalName;
    private BigDecimal goalAmount;
    private BigDecimal currentAmount;
    private LocalDate targetDate;
    
    // Constructors, Getters and Setters
    public FinancialGoal() {}
    
    public FinancialGoal(Long userId, String goalName, BigDecimal goalAmount, 
                        BigDecimal currentAmount, LocalDate targetDate) {
        this.userId = userId;
        this.goalName = goalName;
        this.goalAmount = goalAmount;
        this.currentAmount = currentAmount;
        this.targetDate = targetDate;
    }
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public String getGoalName() { return goalName; }
    public void setGoalName(String goalName) { this.goalName = goalName; }
    
    public BigDecimal getGoalAmount() { return goalAmount; }
    public void setGoalAmount(BigDecimal goalAmount) { this.goalAmount = goalAmount; }
    
    public BigDecimal getCurrentAmount() { return currentAmount; }
    public void setCurrentAmount(BigDecimal currentAmount) { this.currentAmount = currentAmount; }
    
    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }
}