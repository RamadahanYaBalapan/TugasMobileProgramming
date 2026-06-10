package com.example.projectakhir;

public class Transaction {
    private double amount;
    private String category;
    private String date;
    private String description;
    private boolean isIncome;

    public Transaction(double amount, String category, String date, String description, boolean isIncome) {
        this.amount = amount;
        this.category = category;
        this.date = date;
        this.description = description;
        this.isIncome = isIncome;
    }

    public double getAmount() { return amount; }
    public String getCategory() { return category; }
    public String getDate() { return date; }
    public String getDescription() { return description; }
    public boolean isIncome() { return isIncome; }
}
