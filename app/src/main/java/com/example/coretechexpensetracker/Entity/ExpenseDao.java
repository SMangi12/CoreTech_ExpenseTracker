package com.example.coretechexpensetracker.Entity;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface ExpenseDao {
    @Insert
    long insert(Expense e);

    @Update
    void update(Expense e);

    @Delete
    void delete(Expense e);

    @Query("SELECT * FROM expenses ORDER BY dateEpochDay DESC, id DESC")
    LiveData<List<Expense>> getAll();
    @Query("SELECT * FROM expenses WHERE id = :expenseId LIMIT 1")
    Expense getExpenseById(int expenseId);


    @Query("SELECT * FROM expenses WHERE dateEpochDay BETWEEN :startEpochDay AND :endEpochDay ORDER BY dateEpochDay DESC, id DESC")
    LiveData<List<Expense>> getByMonth(long startEpochDay, long endEpochDay);

    @Query("SELECT IFNULL(SUM(amount),0) FROM expenses WHERE dateEpochDay BETWEEN :startEpochDay AND :endEpochDay")
    LiveData<Double> getMonthlyTotal(long startEpochDay, long endEpochDay);

    @Query("SELECT category, IFNULL(SUM(amount),0) AS total " +
            "FROM expenses " +
            "WHERE dateEpochDay BETWEEN :startEpochDay AND :endEpochDay " +
            "GROUP BY category")
    LiveData<List<CategoryTotal>> getCategoryTotals(long startEpochDay, long endEpochDay);
}
