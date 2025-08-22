////package com.example.coretechexpensetracker;
////
////import android.os.Build;
////import android.os.Bundle;
////import android.util.Log;
////import android.widget.Button;
////import android.widget.EditText;
////import android.widget.Spinner;
////import android.widget.Toast;
////
////import androidx.appcompat.app.AppCompatActivity;
////
////import com.example.coretechexpensetracker.Entity.Expense;
////import com.example.coretechexpensetracker.Entity.ExpenseRepository;
////
////import java.time.LocalDate;
////import java.time.format.DateTimeFormatter;
////
////public class AddExpenseActivity extends AppCompatActivity {
////
////    private EditText etAmount, etDate, etDescription;
////    private Spinner spinnerCategory;
////    private Button btnSave;
////
////    private ExpenseRepository repository;
////    private int expenseId = -1; // default for "add"
////    private Expense existingExpense;
////
//////    @Override
//////    protected void onCreate(Bundle savedInstanceState) {
//////        super.onCreate(savedInstanceState);
//////        setContentView(R.layout.dialog_add_expense);
//////
//////        // Initialize views
//////        etAmount = findViewById(R.id.etAmount);
//////        etDate = findViewById(R.id.etDate);
//////        etDescription = findViewById(R.id.etDescription);
//////        spinnerCategory = findViewById(R.id.spinnerCategory);
//////        btnSave = findViewById(R.id.btnSave);
//////
//////        repository = new ExpenseRepository(getApplication());
//////
//////        // Check if we are editing an existing expense
//////        if (getIntent().hasExtra("expense_id")) {
//////            expenseId = getIntent().getIntExtra("expense_id", -1);
//////            Log.d("DEBUG", "Expense ID: " + expenseId);
//////Toast toast=new Toast(this);
//////toast.setText("Expense Id" +expenseId);
//////toast.show();
//////            double amount = getIntent().getDoubleExtra("amount", 0);
//////            String category = getIntent().getStringExtra("category");
//////            long date = getIntent().getLongExtra("date", 0);
//////            String description = getIntent().getStringExtra("description");
//////
//////            // Pre-fill the fields
//////            etAmount.setText(String.valueOf(amount));
//////            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//////                etDate.setText(LocalDate.ofEpochDay(date).toString()); // convert epoch back to string
//////            }
//////            etDescription.setText(description);
//////
//////            // Set category spinner
//////            for (int i = 0; i < spinnerCategory.getCount(); i++) {
//////                if (spinnerCategory.getItemAtPosition(i).toString().equals(category)) {
//////                    spinnerCategory.setSelection(i);
//////                    break;
//////                }
//////            }
//////
//////            btnSave.setText("Update Expense");
//////        }
//////
//////        // Save or Update logic
//////        btnSave.setOnClickListener(v -> {
//////            try {
//////                double amount = Double.parseDouble(etAmount.getText().toString());
//////                LocalDate localDate = null;
//////                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//////                    localDate = LocalDate.parse(etDate.getText().toString(),
//////                            DateTimeFormatter.ofPattern("yyyy-MM-dd"));
//////                }
//////                long epochDay = 0;
//////                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//////                    epochDay = localDate.toEpochDay();
//////                }
//////                String category = spinnerCategory.getSelectedItem().toString();
//////                String description = etDescription.getText().toString();
//////
//////                if (expenseId == -1) {
//////                    // Add New
//////                    Expense newExpense = new Expense(amount, category, epochDay, description);
//////                    repository.insert(newExpense);
//////                    Toast.makeText(this, "Expense added!", Toast.LENGTH_SHORT).show();
//////                } else {
//////                    // Update Existing
//////                    Expense updatedExpense = new Expense(amount, category, epochDay, description);
//////                    updatedExpense.setId(expenseId);
//////                    repository.update(updatedExpense);
//////                    Toast.makeText(this, "Expense updated!", Toast.LENGTH_SHORT).show();
//////                }
//////
//////                finish();
//////
//////            } catch (Exception e) {
//////                Toast.makeText(this, "Please check your input!", Toast.LENGTH_SHORT).show();
//////                e.printStackTrace();
//////            }
//////        });
//////    }
////@Override
////protected void onCreate(Bundle savedInstanceState) {
////    super.onCreate(savedInstanceState);
////    setContentView(R.layout.dialog_add_expense);
////
////    EditText amount = findViewById(R.id.etAmount);
////    EditText date = findViewById(R.id.etDate);
////    EditText description = findViewById(R.id.etDescription);
////    Spinner category = findViewById(R.id.spinnerCategory);
////    Button save = findViewById(R.id.btnSave);
////
////    ExpenseRepository repository = new ExpenseRepository(getApplication());
////
////    // Check if editing
////    int expenseId = getIntent().getIntExtra("expense_id", -1);
////    if (expenseId != -1) {
////        // Pre-fill fields
////        amount.setText(String.valueOf(getIntent().getDoubleExtra("amount", 0)));
////        description.setText(getIntent().getStringExtra("description"));
////        date.setText(String.valueOf(getIntent().getLongExtra("date", 0)));
////        // Optionally set spinner value for category
////    }
////
////    save.setOnClickListener(v -> {
////        double amt = Double.parseDouble(amount.getText().toString());
////        String cat = category.getSelectedItem().toString();
////        long dateEpoch = Long.parseLong(date.getText().toString());
////        String desc = description.getText().toString();
////
////        if (expenseId == -1) {
////            // Add new expense
////            repository.insert(new Expense(amt, cat, dateEpoch, desc));
////        } else {
////            // Update existing expense
////            Expense updated = new Expense(amt, cat, dateEpoch, desc);
////            updated.setId(expenseId);
////            repository.update(updated);
////        }
////
////        finish();
////    });
////}
////
////}
//
//package com.example.coretechexpensetracker;
//
//import android.os.Build;
//import android.os.Bundle;
//import android.widget.Button;
//import android.widget.EditText;
//import android.widget.Spinner;
//import android.widget.Toast;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import com.example.coretechexpensetracker.Entity.Expense;
//import com.example.coretechexpensetracker.Entity.ExpenseRepository;
//
//import java.time.LocalDate;
//import java.time.format.DateTimeFormatter;
//
//public class AddExpenseActivity extends AppCompatActivity {
//
//    private EditText etAmount, etDate, etDescription;
//    private Spinner spinnerCategory;
//    private Button btnSave;
//
//    private ExpenseRepository repository;
//    private int expenseId = -1; // Default: adding new expense
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.dialog_add_expense);
//
//        // Initialize views
//        etAmount = findViewById(R.id.etAmount);
//        etDate = findViewById(R.id.etDate);
//        etDescription = findViewById(R.id.etDescription);
//        spinnerCategory = findViewById(R.id.spinnerCategory);
//        btnSave = findViewById(R.id.btnSave);
//
//        repository = new ExpenseRepository(getApplication());
//
//        // Check if editing existing expense
//        if (getIntent().hasExtra("expense_id")) {
//            expenseId = getIntent().getIntExtra("expense_id", -1);
//            double amount = getIntent().getDoubleExtra("amount", 0);
//            String category = getIntent().getStringExtra("category");
//            long dateEpoch = getIntent().getLongExtra("date", 0);
//            String description = getIntent().getStringExtra("description");
//
//            // Prefill fields for editing
//            etAmount.setText(String.valueOf(amount));
//
//            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                LocalDate localDate = LocalDate.ofEpochDay(dateEpoch);
//                etDate.setText(localDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
//            }
//
//            etDescription.setText(description);
//
//            // Set spinner category
//            for (int i = 0; i < spinnerCategory.getCount(); i++) {
//                if (spinnerCategory.getItemAtPosition(i).toString().equals(category)) {
//                    spinnerCategory.setSelection(i);
//                    break;
//                }
//            }
//
//            btnSave.setText("Update Expense");
//        }
//
//        // Save or update functionality
//        btnSave.setOnClickListener(v -> {
//            try {
//                double amount = Double.parseDouble(etAmount.getText().toString());
//                String category = spinnerCategory.getSelectedItem().toString();
//                String description = etDescription.getText().toString();
//
//                // Convert date string to epoch
//                long epochDay = 0;
//                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                    LocalDate localDate = LocalDate.parse(
//                            etDate.getText().toString(),
//                            DateTimeFormatter.ofPattern("yyyy-MM-dd")
//                    );
//                    epochDay = localDate.toEpochDay();
//                }
//
//                if (expenseId == -1) {
//                    // Adding new expense
//                    Expense newExpense = new Expense(amount, category, epochDay, description);
//                    repository.insert(newExpense);
//                    Toast.makeText(this, "Expense added successfully!", Toast.LENGTH_SHORT).show();
//                } else {
//                    // Updating existing expense
////                    Expense updatedExpense = new Expense(amount, category, epochDay, description);
////                    updatedExpense.setId(expenseId);
////                    repository.update(updatedExpense);
////                    Toast.makeText(this, "Expense updated successfully!", Toast.LENGTH_SHORT).show();
//
//
//                    // Fetch the existing expense from DB
//                    new Thread(() -> {
//                        Expense existingExpense = repository.getExpenseById(expenseId);
//                        runOnUiThread(() -> {
//                            if (existingExpense != null) {
//                                etAmount.setText(String.valueOf(existingExpense.getAmount()));
//
//                                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
//                                    LocalDate localDate = LocalDate.ofEpochDay(existingExpense.getDateEpochDay());
//                                    etDate.setText(localDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
//                                }
//
//                                etDescription.setText(existingExpense.getDescription());
//
//                                for (int i = 0; i < spinnerCategory.getCount(); i++) {
//                                    if (spinnerCategory.getItemAtPosition(i).toString()
//                                            .equals(existingExpense.getCategory())) {
//                                        spinnerCategory.setSelection(i);
//                                        break;
//                                    }
//                                }
//
//                                btnSave.setText("Update Expense");
//                            }
//                        });
//                    }).start();
//
//
//                }
//
//                finish();
//
//            } catch (Exception e) {
//                Toast.makeText(this, "Please check your input!", Toast.LENGTH_SHORT).show();
//                e.printStackTrace();
//            }
//        });
//    }
//}

package com.example.coretechexpensetracker;

import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.coretechexpensetracker.Entity.Expense;
import com.example.coretechexpensetracker.Entity.ExpenseRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class AddExpenseActivity extends AppCompatActivity {

    private EditText etAmount, etDate, etDescription;
    private Spinner spinnerCategory;
    private Button btnSave;

    private ExpenseRepository repository;
    private int expenseId = -1;
    private Expense existingExpense; // Hold the object to update

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.dialog_add_expense);

        // Initialize views
        etAmount = findViewById(R.id.etAmount);
        etDate = findViewById(R.id.etDate);
        etDescription = findViewById(R.id.etDescription);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnSave = findViewById(R.id.btnSave);

        repository = new ExpenseRepository(getApplication());

        // Check if editing an existing expense
        if (getIntent().hasExtra("expense_id")) {
            expenseId = getIntent().getIntExtra("expense_id", -1);

            // Load the existing expense from DB in background
            new Thread(() -> {
                existingExpense = repository.getExpenseById(expenseId);
                runOnUiThread(() -> {
                    if (existingExpense != null) {
                        etAmount.setText(String.valueOf(existingExpense.getAmount()));

                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                            LocalDate localDate = LocalDate.ofEpochDay(existingExpense.getDateEpochDay());
                            etDate.setText(localDate.format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
                        }

                        etDescription.setText(existingExpense.getDescription());

                        // Set the category spinner
                        for (int i = 0; i < spinnerCategory.getCount(); i++) {
                            if (spinnerCategory.getItemAtPosition(i).toString()
                                    .equals(existingExpense.getCategory())) {
                                spinnerCategory.setSelection(i);
                                break;
                            }
                        }

                        btnSave.setText("Update Expense");
                    }
                });
            }).start();
        }

        // Handle save/update button click
        btnSave.setOnClickListener(v -> {
            try {
                double amount = Double.parseDouble(etAmount.getText().toString());
                String category = spinnerCategory.getSelectedItem().toString();
                String description = etDescription.getText().toString();

                long epochDay;
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    LocalDate localDate = LocalDate.parse(
                            etDate.getText().toString(),
                            DateTimeFormatter.ofPattern("yyyy-MM-dd")
                    );
                    epochDay = localDate.toEpochDay();
                } else {
                    epochDay = 0;
                }

                if (expenseId == -1) {
                    // Add new expense
                    Expense newExpense = new Expense(amount, category, epochDay, description);
                    repository.insert(newExpense);
                    Toast.makeText(this, "Expense added successfully!", Toast.LENGTH_SHORT).show();
                } else {
                    // Update existing expense
                    new Thread(() -> {
                        if (existingExpense != null) {
                            existingExpense.setAmount(amount);
                            existingExpense.setCategory(category);
                            existingExpense.setDateEpochDay(epochDay);
                            existingExpense.setDescription(description);

                            repository.update(existingExpense);
                        }

                        runOnUiThread(() -> {
                            Toast.makeText(this, "Expense updated successfully!", Toast.LENGTH_SHORT).show();
                            finish();
                        });
                    }).start();
                    return; // Exit so finish() doesn't run twice
                }

                finish();

            } catch (Exception e) {
                Toast.makeText(this, "Please check your input!", Toast.LENGTH_SHORT).show();
                e.printStackTrace();
            }
        });
    }
}
