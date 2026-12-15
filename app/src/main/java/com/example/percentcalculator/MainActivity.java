package com.example.percentcalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText etNumber = findViewById(R.id.etNumber);
        EditText etPercent = findViewById(R.id.etPercent);
        Button btnCalculate = findViewById(R.id.btnCalculate);
        TextView tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {
            String numberStr = etNumber.getText().toString().trim().replace(',', '.');
            String percentStr = etPercent.getText().toString().trim().replace(',', '.');

            if (numberStr.isEmpty() || percentStr.isEmpty()) {
                tvResult.setText("Заповніть обидва поля");
                return;
            }

            try {
                double number = Double.parseDouble(numberStr);
                double percent = Double.parseDouble(percentStr);
                double result = number * percent / 100.0;

                if (result % 1.0 == 0.0) {
                    tvResult.setText(String.format(Locale.US, "Результат: %d", (long) result));
                } else {
                    tvResult.setText(String.format(Locale.US, "Результат: %s", result));
                }
            } catch (NumberFormatException e) {
                tvResult.setText("Некоректне число");
            }
        });
    }
}