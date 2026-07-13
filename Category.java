package com.expensetracker.model;

import java.time.LocalDateTime;

public class Category {
    private int id;
    private int userId;
    private String name;
    private String description;
    private String color;
    private LocalDateTime createdAt;

    // Constructors
    public Category() {}

    public Category(int userId, String name) {
        this.userId = userId;
        this.name = name;
    }

    public Category(int userId, String name, String description, String color) {
        this.userId = userId;
        this.name = name;
        this.description = description;
        this.color = color;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Category{" +
                "id=" + id +
                ", userId=" + userId +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", color='" + color + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
