package com.example.coretechexpensetracker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

import com.example.coretechexpensetracker.Entity.Expense;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ExpenseAdapter extends ListAdapter<Expense, ExpenseAdapter.ExpenseViewHolder> {

    public interface OnItemClickListener {
        void onEdit(Expense expense);
        void onDelete(Expense expense);
    }

    private final OnItemClickListener listener;

    public ExpenseAdapter(OnItemClickListener listener) {
        super(DIFF_CALLBACK);
        this.listener = listener;
    }
    private static String formatDate(long epochDay) {
        LocalDate date = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            date = LocalDate.ofEpochDay(epochDay);
        }
        DateTimeFormatter formatter = null;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            return date.format(formatter);
        }
        return "23-08-2025";
    }

    private static final DiffUtil.ItemCallback<Expense> DIFF_CALLBACK = new DiffUtil.ItemCallback<Expense>() {
        @Override
        public boolean areItemsTheSame(@NonNull Expense oldItem, @NonNull Expense newItem) {
            return oldItem.getId() == newItem.getId();
        }

        @Override

        public boolean areContentsTheSame(@NonNull Expense oldItem, @NonNull Expense newItem) {
            return oldItem.getAmount() == newItem.getAmount()
                    && oldItem.getCategory().equals(newItem.getCategory())
                    && oldItem.getDateEpochDay() == newItem.getDateEpochDay()
                    && oldItem.getDescription().equals(newItem.getDescription());
        }

    };

    @NonNull
    @Override
    public ExpenseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_expense, parent, false);
        return new ExpenseViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull ExpenseViewHolder holder, int position) {
        Expense expense = getItem(position);
        holder.bind(expense, listener);
    }

    public static class ExpenseViewHolder extends RecyclerView.ViewHolder {
        private final TextView tvAmount, tvCategory, tvDate, tvDescription;
        private final ImageView btnEdit, btnDelete;

        public ExpenseViewHolder(@NonNull View itemView) {
            super(itemView);
            tvAmount = itemView.findViewById(R.id.tvAmount);
            tvCategory = itemView.findViewById(R.id.tvCategory);
            tvDate = itemView.findViewById(R.id.tvDate);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }

//        public void bind(final Expense expense, final OnItemClickListener listener) {
//            tvAmount.setText("₹ " + expense.getAmount());
//            tvCategory.setText(expense.getCategory());
//            tvDate.setText(expense.getDate());
//            tvDescription.setText(expense.getDescription());
//
//            btnEdit.setOnClickListener(v -> listener.onEdit(expense));
//            btnDelete.setOnClickListener(v -> listener.onDelete(expense));
//
//        }
public void bind(final Expense expense, final OnItemClickListener listener) {
    tvAmount.setText("₹ " + expense.getAmount());
    tvCategory.setText(expense.getCategory());

    // Convert epochDay to readable format
    LocalDate date = null;
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        date = LocalDate.ofEpochDay(expense.getDateEpochDay());
    }
    tvDate.setText(date.toString());

    tvDescription.setText(expense.getDescription());

    btnEdit.setOnClickListener(v -> listener.onEdit(expense));
    btnDelete.setOnClickListener(v -> listener.onDelete(expense));
}

    }
}
