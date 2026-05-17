package com.example.fitapp.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;

public class EntryActivity extends BaseActivity {

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_calculator;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_entry);

        EditText etWeight = findViewById(R.id.etWeight);
        EditText etHeight = findViewById(R.id.etHeight);
        Button btnCalculate = findViewById(R.id.btnCalculate);

        btnCalculate.setOnClickListener(v -> {
            String weightText = etWeight.getText().toString().trim();
            String heightText = etHeight.getText().toString().trim();

            if (weightText.isEmpty() || heightText.isEmpty()) {
                Toast.makeText(this, getString(R.string.entry_toast_empty), Toast.LENGTH_SHORT).show();
                return;
            }

            double weight, height;
            try {
                weight = Double.parseDouble(weightText);
                height = Double.parseDouble(heightText);
            } catch (NumberFormatException e) {
                Toast.makeText(this, getString(R.string.entry_toast_invalid), Toast.LENGTH_SHORT).show();
                return;
            }

            if (weight <= 0 || height <= 0) {
                Toast.makeText(this, getString(R.string.entry_toast_positive), Toast.LENGTH_SHORT).show();
                return;
            }

            Intent intent = new Intent(this, ResultActivity.class);
            intent.putExtra(ResultActivity.EXTRA_WEIGHT, weight);
            intent.putExtra(ResultActivity.EXTRA_HEIGHT, height);
            startActivity(intent);
        });
    }
}
