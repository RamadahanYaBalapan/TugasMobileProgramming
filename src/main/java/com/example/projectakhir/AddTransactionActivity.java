package com.example.projectakhir;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;
import android.content.Intent;

public class AddTransactionActivity extends AppCompatActivity {

    EditText etAmount, etDescription;
    Spinner spinnerCategory;
    RadioGroup rgTransactionType;
    Button btnSave;

    String[] categories = {"Food & Beverage", "Transport", "Entertainment", "Shopping", "Health", "Education", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_transaction);

        // hook up views
        etAmount = findViewById(R.id.etAmount);
        etDescription = findViewById(R.id.etDescription);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        rgTransactionType = findViewById(R.id.rgTransactionType);
        btnSave = findViewById(R.id.btnSave);

        // populate spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categories);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(adapter);

        Intent intent = getIntent();
        if (intent.getBooleanExtra("edit", false)) {
            etAmount.setText(String.valueOf(intent.getDoubleExtra("amount", 0)));
            etDescription.setText(intent.getStringExtra("description"));

            // pre-select category in spinner
            String category = intent.getStringExtra("category");
            for (int i = 0; i < categories.length; i++) {
                if (categories[i].equals(category)) {
                    spinnerCategory.setSelection(i);
                    break;
                }
            }

            // pre-select income/expense
            boolean isIncome = intent.getBooleanExtra("isIncome", false);
            if (isIncome) rgTransactionType.check(R.id.rbIncome);
            else rgTransactionType.check(R.id.rbExpense);
        }

        btnSave.setOnClickListener(v -> saveTransaction());


    }

    void saveTransaction() {
        String amountStr = etAmount.getText().toString();
        String description = etDescription.getText().toString();
        String category = spinnerCategory.getSelectedItem().toString();
        boolean isIncome = rgTransactionType.getCheckedRadioButtonId() == R.id.rbIncome;

        // basic validation
        if (amountStr.isEmpty() || description.isEmpty()) {
            Toast.makeText(this, "Please fill in all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double amount = Double.parseDouble(amountStr);
        String date = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault()).format(new java.util.Date());
        Transaction transaction = new Transaction(amount, category, date, description, isIncome);

        // pass transaction back to MainActivity
        Intent result = new Intent();
        result.putExtra("amount", amount);
        result.putExtra("category", category);
        result.putExtra("date", date);
        result.putExtra("description", description);
        result.putExtra("isIncome", isIncome);
        result.putExtra("edit", getIntent().getBooleanExtra("edit", false));
        result.putExtra("position", getIntent().getIntExtra("position", -1));
        setResult(RESULT_OK, result);
        finish();
    }
}