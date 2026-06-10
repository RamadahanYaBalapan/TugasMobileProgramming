package com.example.projectakhir;

public class Budget {
    private String category;
    private double limit;
    private double currentSpending;

    public Budget(String category, double limit) {
        this.category = category;
        this.limit = limit;
        this.currentSpending = 0;
    }

    public void addSpending(double amount) { currentSpending += amount; }
    public boolean isOverBudget() { return currentSpending > limit; }
    public double getRemaining() { return limit - currentSpending; }
    public String getCategory() { return category; }
    public double getLimit() { return limit; }
    public double getCurrentSpending() { return currentSpending; }
}
