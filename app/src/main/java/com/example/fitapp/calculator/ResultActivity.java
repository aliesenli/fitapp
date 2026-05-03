package com.example.fitapp.calculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fitapp.R;
import com.example.fitapp.util.BMI;

public class ResultActivity extends AppCompatActivity {

    public static final String EXTRA_WEIGHT = "extra_weight";
    public static final String EXTRA_HEIGHT = "extra_height";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        double weight = getIntent().getDoubleExtra(EXTRA_WEIGHT, 0);
        double height = getIntent().getDoubleExtra(EXTRA_HEIGHT, 0);

        BMI bmi = new BMI(weight, height);

        TextView tvBmiValue = findViewById(R.id.tvBmiValue);
        TextView tvBmiCategory = findViewById(R.id.tvBmiCategory);
        Button btnBack = findViewById(R.id.btnBack);

        tvBmiValue.setText(String.format("BMI: %.2f", bmi.getValue()));
        tvBmiCategory.setText("Kategorie: " + bmi.getCategory());

        btnBack.setOnClickListener(v -> finish());
    }
}
