package org.example.model;

import java.time.LocalDate;

public class Expense {
    private LocalDate date;
    private double amount;
    private String description;
    private Category category;

    public Expense(LocalDate date, double amount, String description) {
        this.date = date;
        this.amount = amount;
        this.description = description;
        this.category = Category.UNKNOWN;
    }

    // Getters and Setters
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }

    @Override
    public String toString() {
        return "Expense{" +
                "date=" + date +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", category=" + category +
                '}';
    }
}