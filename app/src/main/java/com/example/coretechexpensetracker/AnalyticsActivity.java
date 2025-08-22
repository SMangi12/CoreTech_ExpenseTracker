package com.example.coretechexpensetracker;

import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Observer;

import com.example.coretechexpensetracker.Entity.CategoryTotal;
import com.example.coretechexpensetracker.Entity.ExpenseRepository;
import com.github.mikephil.charting.charts.BarChart;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.BarData;
import com.github.mikephil.charting.data.BarDataSet;
import com.github.mikephil.charting.data.BarEntry;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class AnalyticsActivity extends AppCompatActivity {

    private TextView tvTotalAmount, tvMonthLabel;
    private PieChart pieChart;
    private BarChart barChart;
    private Button btnExportCsv, btnExportPdf;

    private ExpenseRepository repository;
    private final NumberFormat currency = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.analytics);

        tvMonthLabel = findViewById(R.id.tvMonthLabel);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        pieChart = findViewById(R.id.pieChart);
        barChart = findViewById(R.id.barChart);
        btnExportCsv = findViewById(R.id.btnExportCsv);
        btnExportPdf = findViewById(R.id.btnExportPdf);

        repository = new ExpenseRepository(getApplication());

        // Month label
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            LocalDate now = LocalDate.now();
            String label = now.getMonth().getDisplayName(TextStyle.FULL, Locale.getDefault()) + " " + now.getYear();
            tvMonthLabel.setText(label);
        } else {
            tvMonthLabel.setText("This Month");
        }

        // Observe total
        repository.getThisMonthTotal().observe(this, total -> {
            double t = total == null ? 0.0 : total;
            tvTotalAmount.setText(currency.format(t));
        });

        // Observe category totals -> charts
        repository.getThisMonthCategoryTotals().observe(this, new Observer<List<CategoryTotal>>() {
            @Override
            public void onChanged(List<CategoryTotal> categoryTotals) {
                renderPie(categoryTotals);
                renderBar(categoryTotals);
            }
        });

//        // Optional exports
//        btnExportCsv.setOnClickListener(v -> ExportUtils.exportCurrentMonthCsv(this, repository));
//        btnExportPdf.setOnClickListener(v -> ExportUtils.exportCurrentMonthPdf(this, repository));
    }

    private void renderPie(List<CategoryTotal> list) {
        ArrayList<PieEntry> entries = new ArrayList<>();
        for (CategoryTotal ct : list) {
            if (ct.total > 0) {
                entries.add(new PieEntry((float) ct.total, ct.category));
            }
        }

        PieDataSet dataSet = new PieDataSet(entries, "");
        dataSet.setSliceSpace(2f);
        dataSet.setValueTextSize(12f);
        dataSet.setValueTypeface(Typeface.DEFAULT_BOLD);

        // Use MPAndroidChart default colors; or provide a palette if you want fixed ones
        // dataSet.setColors(ColorTemplate.MATERIAL_COLORS);

        PieData data = new PieData(dataSet);

        pieChart.setUsePercentValues(false);
        pieChart.setDrawHoleEnabled(true);
        pieChart.setHoleRadius(45f);
        pieChart.setTransparentCircleRadius(50f);
        pieChart.setEntryLabelTextSize(12f);

        Legend legend = pieChart.getLegend();
        legend.setEnabled(true);
        legend.setWordWrapEnabled(true);

        Description d = new Description();
        d.setText("");
        pieChart.setDescription(d);

        pieChart.setData(data);
        pieChart.invalidate();
    }

    private void renderBar(List<CategoryTotal> list) {
        ArrayList<BarEntry> entries = new ArrayList<>();
        final ArrayList<String> labels = new ArrayList<>();

        int index = 0;
        for (CategoryTotal ct : list) {
            if (ct.total > 0) {
                entries.add(new BarEntry(index, (float) ct.total));
                labels.add(ct.category);
                index++;
            }
        }

        BarDataSet set = new BarDataSet(entries, "Categories");
         set.setColors(ColorTemplate.MATERIAL_COLORS);

        BarData data = new BarData(set);
        data.setBarWidth(0.6f);




        barChart.setData(data);
        barChart.getXAxis().setGranularity(1f);
        barChart.getXAxis().setLabelCount(labels.size());
//        barChart.getXAxis().setValueFormatter((value, axis) -> {
////            int i = (int) value;
//            //int i = Math.round(value);
//            return i >= 0 && i < labels.size() ? labels.get(i) : "";
//        });
        barChart.getXAxis().setValueFormatter(new ValueFormatter() {
            @Override
            public String getFormattedValue(float value) {
                int i = Math.round(value);
                return (i >= 0 && i < labels.size()) ? labels.get(i) : "";
            }
        });

        barChart.getAxisRight().setEnabled(false);

        Description d = new Description();
        d.setText("");
        barChart.setDescription(d);

        barChart.setFitBars(true);
        barChart.invalidate();
    }
}
