package com.example.coretechexpensetracker.Entity;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;


import java.util.List;

public class ExpenseViewModel extends AndroidViewModel {
    private final ExpenseRepository repo;

    public ExpenseViewModel(@NonNull Application application) {
        super(application);
        repo = new ExpenseRepository(application);
    }

    public LiveData<List<Expense>> all() { return repo.getAll(); }
    public LiveData<List<Expense>> thisMonthList() { return repo.getThisMonthList(); }
    public LiveData<Double> thisMonthTotal() { return repo.getThisMonthTotal(); }
    public LiveData<List<CategoryTotal>> thisMonthCategoryTotals() { return repo.getThisMonthCategoryTotals(); }

    public void insert(Expense e) { repo.insert(e); }
    public void update(Expense e) { repo.update(e); }
    public void delete(Expense e) { repo.delete(e); }
}
