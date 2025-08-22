package com.example.coretechexpensetracker.Entity;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;

public class CategoryTotal {
    @ColumnInfo(name = "category")
    public String category;

    @ColumnInfo(name = "total")
    public double total;

    public CategoryTotal(@NonNull String category, double total) {
        this.category = category;
        this.total = total;
    }

    public String getCategory() { return category; }
    public double getTotal() { return total; }
}
