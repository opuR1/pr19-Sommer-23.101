package com.example.pr19_sommer_23101;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity implements CustomDialogFragment.OnMessageSendListener {

    private TextView textViewDateTime;
    private Button buttonDate;
    private Button buttonTime;
    private Button buttonCustomDialog;
    private Calendar currentDateTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textViewDateTime = findViewById(R.id.textViewDateTime);
        buttonDate = findViewById(R.id.buttonDate);
        buttonTime = findViewById(R.id.buttonTime);
        buttonCustomDialog = findViewById(R.id.buttonCustomDialog);

        currentDateTime = Calendar.getInstance();

        updateDateTimeDisplay();

        buttonDate.setOnClickListener(v -> {
            int year = currentDateTime.get(Calendar.YEAR);
            int month = currentDateTime.get(Calendar.MONTH);
            int day = currentDateTime.get(Calendar.DAY_OF_MONTH);

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    MainActivity.this,
                    (view, selectedYear, selectedMonth, selectedDay) -> {
                        currentDateTime.set(Calendar.YEAR, selectedYear);
                        currentDateTime.set(Calendar.MONTH, selectedMonth);
                        currentDateTime.set(Calendar.DAY_OF_MONTH, selectedDay);
                        updateDateTimeDisplay();
                    },
                    year, month, day);
            datePickerDialog.show();
        });

        buttonTime.setOnClickListener(v -> {
            int hour = currentDateTime.get(Calendar.HOUR_OF_DAY);
            int minute = currentDateTime.get(Calendar.MINUTE);

            TimePickerDialog timePickerDialog = new TimePickerDialog(
                    MainActivity.this,
                    (view, selectedHour, selectedMinute) -> {
                        currentDateTime.set(Calendar.HOUR_OF_DAY, selectedHour);
                        currentDateTime.set(Calendar.MINUTE, selectedMinute);
                        updateDateTimeDisplay();
                    },
                    hour, minute, true);
            timePickerDialog.show();
        });

        buttonCustomDialog.setOnClickListener(v -> {
            CustomDialogFragment dialog = new CustomDialogFragment();
            dialog.show(getSupportFragmentManager(), "customDialog");
        });
    }

    private void updateDateTimeDisplay() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss", Locale.getDefault());
        String dateTimeString = formatter.format(currentDateTime.getTime());
        textViewDateTime.setText("Текущая дата и время:\n" + dateTimeString);
    }

    @Override
    public void onMessageSent(String message) {
        if (message.isEmpty()) {
            Toast.makeText(this, "Сообщение пустое!", Toast.LENGTH_SHORT).show();
        } else {
            String currentText = textViewDateTime.getText().toString();
            textViewDateTime.setText(currentText + "\n\nСообщение: " + message);
            Toast.makeText(this, "Сообщение получено: " + message, Toast.LENGTH_SHORT).show();
        }
    }
}