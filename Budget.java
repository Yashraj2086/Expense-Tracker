package com.expensetracker.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Budget {
    private int id;
    private int userId;
    private Integer categoryId;
    private String month;
    private BigDecimal limitAmount;
    private int alertPercentage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Constructors
    public Budget() {}

    public Budget(int userId, String month, BigDecimal limitAmount) {
        this.userId = userId;
        this.month = month;
        this.limitAmount = limitAmount;
        this.alertPercentage = 80;
    }

    public Budget(int userId, Integer categoryId, String month, BigDecimal limitAmount, int alertPercentage) {
        this.userId = userId;
        this.categoryId = categoryId;
        this.month = month;
        this.limitAmount = limitAmount;
        this.alertPercentage = alertPercentage;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public Integer getCategoryId() { return categoryId; }
    public void setCategoryId(Integer categoryId) { this.categoryId = categoryId; }

    public String getMonth() { return month; }
    public void setMonth(String month) { this.month = month; }

    public BigDecimal getLimitAmount() { return limitAmount; }
    public void setLimitAmount(BigDecimal limitAmount) { this.limitAmount = limitAmount; }

    public int getAlertPercentage() { return alertPercentage; }
    public void setAlertPercentage(int alertPercentage) { this.alertPercentage = alertPercentage; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Budget{" +
                "id=" + id +
                ", userId=" + userId +
                ", categoryId=" + categoryId +
                ", month='" + month + '\'' +
                ", limitAmount=" + limitAmount +
                ", alertPercentage=" + alertPercentage +
                '}';
    }
}
