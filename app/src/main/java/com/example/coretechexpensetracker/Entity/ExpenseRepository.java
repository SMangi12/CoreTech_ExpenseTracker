package com.example.coretechexpensetracker.Entity;

import android.app.Application;
import android.os.Build;

import androidx.lifecycle.LiveData;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ExpenseRepository {
    private final ExpenseDao dao;
    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public ExpenseRepository(Application app) {
        dao = AppDatabase.get(app).expenseDao();
    }

    public LiveData<List<Expense>> getAll() { return dao.getAll(); }

    public LiveData<List<Expense>> getThisMonthList() {
        long[] r = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            r = monthRange(LocalDate.now());
        }
        return dao.getByMonth(r[0], r[1]);
    }
    public Expense getExpenseById(int id) {
        return dao.getExpenseById(id);
    }


    public LiveData<Double> getThisMonthTotal() {
        long[] r = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            r = monthRange(LocalDate.now());
        }
        return dao.getMonthlyTotal(r[0], r[1]);
    }

    public LiveData<List<CategoryTotal>> getThisMonthCategoryTotals() {
        long[] r = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            r = monthRange(LocalDate.now());
        }
        return dao.getCategoryTotals(r[0], r[1]);
    }

    public void insert(Expense e) { io.execute(() -> dao.insert(e)); }
    public void update(Expense e) { io.execute(() -> dao.update(e)); }
    public void delete(Expense e) { io.execute(() -> dao.delete(e)); }

public static long[] monthRange(LocalDate date) {
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        LocalDate start = date.withDayOfMonth(1);
        LocalDate end = date.with(TemporalAdjusters.lastDayOfMonth());
        return new long[]{ start.toEpochDay(), end.toEpochDay() };
    } else {
        // Fallback: Return current day's epoch twice (start = end = today)
        long today = System.currentTimeMillis() / (1000 * 60 * 60 * 24);
        return new long[]{ today, today };
    }
}

}
