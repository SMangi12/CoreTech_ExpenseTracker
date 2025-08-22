package com.example.coretechexpensetracker.Entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "expenses")
public class Expense {
    @PrimaryKey(autoGenerate = true)
    public long id;
    public double amount;        // e.g., 450.00
    public String category;      // Food, Travel, Shopping, Bills
    public long dateEpochDay;    // store LocalDate as epoch day
    public String description;   // optional

    public Expense(double amount, String category, long dateEpochDay, String description) {
        this.amount = amount;
        this.category = category;
        this.dateEpochDay = dateEpochDay;
        this.description = description;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public long getDateEpochDay() {
        return dateEpochDay;
    }

    public void setDateEpochDay(long dateEpochDay) {
        this.dateEpochDay = dateEpochDay;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
