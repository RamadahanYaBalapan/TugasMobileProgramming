package com.example.projectakhir;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String name;
    private double balance;
    private List<Transaction> transactions;

    public Account(String name) {
        this.name = name;
        this.balance = 0;
        this.transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction t) {
        transactions.add(t);
        if (t.isIncome()) balance += t.getAmount();
        else balance -= t.getAmount();
    }

    public void removeTransaction(Transaction t) {
        if (t.isIncome()) balance -= t.getAmount();
        else balance += t.getAmount();
        transactions.remove(t);
    }

    public double getBalance() { return balance; }
    public String getName() { return name; }
    public List<Transaction> getTransactions() { return transactions; }
}
