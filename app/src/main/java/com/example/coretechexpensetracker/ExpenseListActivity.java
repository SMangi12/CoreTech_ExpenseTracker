//package com.example.coretechexpensetracker;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.view.View;
//import android.widget.ImageView;
//import android.widget.TextView;
//import android.widget.Toast;
//
//import androidx.annotation.Nullable;
//import androidx.appcompat.app.AlertDialog;
//import androidx.appcompat.app.AppCompatActivity;
//import androidx.lifecycle.Observer;
//import androidx.recyclerview.widget.LinearLayoutManager;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.example.coretechexpensetracker.Entity.Expense;
//import com.example.coretechexpensetracker.Entity.ExpenseRepository;
//import com.google.android.material.floatingactionbutton.FloatingActionButton;
//
//import java.util.List;
//
//public class ExpenseListActivity extends AppCompatActivity {
//
//    private RecyclerView rvExpenses;
//    private TextView expenseAnalytics;
//    private ImageView fabAddExpense;
//    private ExpenseRepository repository;
//    private ExpenseAdapter adapter;
//
//    private int expenseId = -1; // Default value for new expense
//
//    private static final int ADD_EXPENSE_REQUEST = 100;
//    private static final int EDIT_EXPENSE_REQUEST = 101;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_expense_list);
//
//        // Initialize views
//        rvExpenses = findViewById(R.id.rvExpenses);
//        fabAddExpense = findViewById(R.id.fabAddExpense);
//expenseAnalytics=findViewById(R.id.tvExpense);
//expenseAnalytics.setOnClickListener(v->{
//       Intent intent = new Intent(ExpenseListActivity.this,AnalyticsActivity.class);
//       startActivity(intent);
//});
//        repository = new ExpenseRepository(getApplication());
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//
//        // Setup RecyclerView
//        adapter = new ExpenseAdapter(new ExpenseAdapter.OnItemClickListener() {
//            @Override
//            public void onEdit(Expense expense) {
//                Intent intent = new Intent(ExpenseListActivity.this, AddExpenseActivity.class);
//                intent.putExtra("expense_id", expense.getId());
//                startActivityForResult(intent, EDIT_EXPENSE_REQUEST);
//            }
//
//            @Override
//            public void onDelete(Expense expense) {
//                new AlertDialog.Builder(ExpenseListActivity.this)
//                        .setTitle("Delete Expense")
//                        .setMessage("Are you sure you want to delete this expense?")
//                        .setPositiveButton("Yes", (dialog, which) -> {
//                            repository.delete(expense);
//                            Toast.makeText(ExpenseListActivity.this, "Expense deleted", Toast.LENGTH_SHORT).show();
//                        })
//                        .setNegativeButton("No", null)
//                        .show();
//            }
//        });
//
//        rvExpenses.setLayoutManager(new LinearLayoutManager(this));
//        rvExpenses.setAdapter(adapter);
//
//        // Observe changes from DB
//        repository.getAll().observe(this, new Observer<List<Expense>>() {
//            @Override
//            public void onChanged(List<Expense> expenses) {
//                adapter.submitList(expenses);
//            }
//        });
//
//        // Add new expense
//        fabAddExpense.setOnClickListener(v -> {
//            Intent intent = new Intent(ExpenseListActivity.this, AddExpenseActivity.class);
//            startActivityForResult(intent, ADD_EXPENSE_REQUEST);
//        });
//    }
//
//    @Override
//    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//
//        if (resultCode == RESULT_OK) {
//            if (requestCode == ADD_EXPENSE_REQUEST) {
//                Toast.makeText(this, "Expense added successfully!", Toast.LENGTH_SHORT).show();
//            } else if (requestCode == EDIT_EXPENSE_REQUEST) {
//                Toast.makeText(this, "Expense updated successfully!", Toast.LENGTH_SHORT).show();
//            }
//        }
//    }
//}

package com.example.coretechexpensetracker;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coretechexpensetracker.Entity.Expense;
import com.example.coretechexpensetracker.Entity.ExpenseRepository;

import java.util.List;

public class ExpenseListActivity extends AppCompatActivity {

    private RecyclerView rvExpenses;
    private TextView expenseAnalytics;
    private ImageView fabAddExpense;
    private ExpenseRepository repository;
    private ExpenseAdapter adapter;

    private static final int ADD_EXPENSE_REQUEST = 100;
    private static final int EDIT_EXPENSE_REQUEST = 101;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense_list);

        // Initialize views
        rvExpenses = findViewById(R.id.rvExpenses);
        fabAddExpense = findViewById(R.id.fabAddExpense);
        expenseAnalytics = findViewById(R.id.tvExpense);

        // Analytics section click
        expenseAnalytics.setOnClickListener(v -> {
            Intent intent = new Intent(ExpenseListActivity.this, AnalyticsActivity.class);
            startActivity(intent);
        });

        // Repository instance
        repository = new ExpenseRepository(getApplication());

        // Adapter with edit/delete listeners
        adapter = new ExpenseAdapter(new ExpenseAdapter.OnItemClickListener() {
            @Override
            public void onEdit(Expense expense) {
                Intent intent = new Intent(ExpenseListActivity.this, AddExpenseActivity.class);
                intent.putExtra("expense_id", expense.getId());
                startActivityForResult(intent, EDIT_EXPENSE_REQUEST);
            }

            @Override
            public void onDelete(Expense expense) {
                new AlertDialog.Builder(ExpenseListActivity.this)
                        .setTitle("Delete Expense")
                        .setMessage("Are you sure you want to delete this expense?")
                        .setPositiveButton("Yes", (dialog, which) -> {
                            repository.delete(expense);
                            Toast.makeText(ExpenseListActivity.this, "Expense deleted", Toast.LENGTH_SHORT).show();
                        })
                        .setNegativeButton("No", null)
                        .show();
            }
        });

        rvExpenses.setLayoutManager(new LinearLayoutManager(this));
        rvExpenses.setAdapter(adapter);

        // Observe DB for changes
        repository.getAll().observe(this, new Observer<List<Expense>>() {
            @Override
            public void onChanged(List<Expense> expenses) {
                adapter.submitList(expenses);
            }
        });

        // Add expense button
        fabAddExpense.setOnClickListener(v -> {
            Intent intent = new Intent(ExpenseListActivity.this, AddExpenseActivity.class);
            startActivityForResult(intent, ADD_EXPENSE_REQUEST);
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (resultCode == RESULT_OK) {
            if (requestCode == ADD_EXPENSE_REQUEST) {
                Toast.makeText(this, "Expense added successfully!", Toast.LENGTH_SHORT).show();
            } else if (requestCode == EDIT_EXPENSE_REQUEST) {
                Toast.makeText(this, "Expense updated successfully!", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
