package com.example.projectakhir;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    TextView tvBalance, tvIncome, tvExpense;
    Button btnAddTransaction;
    Account account;
    RecyclerView rvTransactions;
    TransactionAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // initialize account
        account = new Account("My Account");

        // hook up views
        tvBalance = findViewById(R.id.tvBalance);
        tvIncome = findViewById(R.id.tvIncome);
        tvExpense = findViewById(R.id.tvExpense);
        btnAddTransaction = findViewById(R.id.btnAddTransaction);
        rvTransactions = findViewById(R.id.rvTransactions);
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        adapter = new TransactionAdapter(account.getTransactions(), position -> {
            Transaction t = account.getTransactions().get(position);
            account.removeTransaction(t);
            adapter.updateList(account.getTransactions());
            updateDashboard();
        }, position -> {
            Transaction t = account.getTransactions().get(position);
            Intent intent = new Intent(this, AddTransactionActivity.class);
            intent.putExtra("edit", true);
            intent.putExtra("position", position);
            intent.putExtra("amount", t.getAmount());
            intent.putExtra("category", t.getCategory());
            intent.putExtra("date", t.getDate());
            intent.putExtra("description", t.getDescription());
            intent.putExtra("isIncome", t.isIncome());
            startActivityForResult(intent, 2);
        });
        rvTransactions.setAdapter(adapter);

        // update display
        updateDashboard();

        // button click
        btnAddTransaction.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddTransactionActivity.class);
            startActivityForResult(intent, 1);
        });
    }

    void updateDashboard() {
        double income = 0, expense = 0;
        for (Transaction t : account.getTransactions()) {
            if (t.isIncome()) income += t.getAmount();
            else expense += t.getAmount();
        }
        tvBalance.setText("$" + String.format("%.2f", account.getBalance()));
        tvIncome.setText("Income: $" + String.format("%.2f", income));
        tvExpense.setText("Expenses: $" + String.format("%.2f", expense));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_OK) {
            double amount = data.getDoubleExtra("amount", 0);
            String category = data.getStringExtra("category");
            String date = data.getStringExtra("date");
            String description = data.getStringExtra("description");
            boolean isIncome = data.getBooleanExtra("isIncome", false);
            boolean isEdit = data.getBooleanExtra("edit", false);
            int position = data.getIntExtra("position", -1);

            if (isEdit && position != -1) {
                // update existing transaction
                Transaction t = account.getTransactions().get(position);
                account.removeTransaction(t);
                account.addTransaction(new Transaction(amount, category, date, description, isIncome));
            } else {
                // add new transaction
                account.addTransaction(new Transaction(amount, category, date, description, isIncome));
            }

            adapter.updateList(account.getTransactions());
            updateDashboard();
        }
    }

}