package com.example.lesson5;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.snackbar.Snackbar;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        TextView resultTextView = findViewById(R.id.resultTextView);
        Button selectDateButton = findViewById(R.id.selectDateButton);
        Button selectTimeButton = findViewById(R.id.selectTimeButton);
        Button showDialogButton = findViewById(R.id.showDialogButton);

        selectDateButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int year = calendar.get(Calendar.YEAR);
            int month = calendar.get(Calendar.MONTH);
            int day = calendar.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePicker = new DatePickerDialog(MainActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        String date = String.format("%02d.%02d.%04d", selectedDay, selectedMonth + 1, selectedYear);
                        resultTextView.setText(date);
                        Snackbar.make(findViewById(R.id.main), "Дата выбрана", Snackbar.LENGTH_SHORT).show();
                    }, year, month, day);

            datePicker.getDatePicker().setMinDate(System.currentTimeMillis() - 1000);
            datePicker.show();
        });

        selectTimeButton.setOnClickListener(v -> {
            Calendar calendar = Calendar.getInstance();
            int hour = calendar.get(Calendar.HOUR_OF_DAY);
            int minute = calendar.get(Calendar.MINUTE);

            TimePickerDialog timePicker = new TimePickerDialog(MainActivity.this,
                    (view, selectedHour, selectedMinute) -> {
                        String time = String.format("%02d:%02d", selectedHour, selectedMinute);
                        resultTextView.setText(time);
                        Snackbar.make(findViewById(R.id.main), "Время выбрано", Snackbar.LENGTH_SHORT).show();
                    }, hour, minute, true);

            timePicker.show();
        });

        showDialogButton.setOnClickListener(v -> {
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Подтверждение")
                    .setMessage("Очистить выбранную дату и время?")
                    .setPositiveButton("Да", (dialog, which) -> {
                        resultTextView.setText("");
                        Snackbar.make(findViewById(R.id.main), "Данные очищены", Snackbar.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("Нет", (dialog, which) -> dialog.dismiss())
                    .setNeutralButton("Отмена", (dialog, which) -> dialog.dismiss())
                    .show();
        });
    }
}
