package com.example.wakacje;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class MainActivity extends AppCompatActivity {

    private DatePicker datePicker;
    private Button btnCalculate;
    private TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        datePicker = findViewById(R.id.datePicker);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateDays();
            }
        });
    }

    private void calculateDays() {

        int day = datePicker.getDayOfMonth();
        int month = datePicker.getMonth();
        int year = datePicker.getYear();


        LocalDate selectedDate = LocalDate.of(year, month + 1, day);
        LocalDate today = LocalDate.now();


        long daysBetween = ChronoUnit.DAYS.between(today, selectedDate);


        if (daysBetween > 0) {
            tvResult.setText("Pozostało " + daysBetween + " dni");
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_green_dark));
        } else if (daysBetween < 0) {
            tvResult.setText("Ta data już minęła!");
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_red_dark));
        } else {
            tvResult.setText("To dzisiaj!");
            tvResult.setTextColor(getResources().getColor(android.R.color.holo_blue_dark));
        }
    }
}