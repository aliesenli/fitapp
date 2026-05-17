package com.example.fitapp.calculator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;
import com.example.fitapp.rating.DetailActivity;
import com.example.fitapp.util.BMI;

public class ResultActivity extends BaseActivity {

    public static final String EXTRA_WEIGHT = "extra_weight";
    public static final String EXTRA_HEIGHT = "extra_height";

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_calculator;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        double weight = getIntent().getDoubleExtra(EXTRA_WEIGHT, 0);
        double height = getIntent().getDoubleExtra(EXTRA_HEIGHT, 0);

        BMI bmi = new BMI(weight, height);
        BMI.Category category = bmi.getCategory();

        TextView tvBmiValue    = findViewById(R.id.tvBmiValue);
        TextView tvBmiCategory = findViewById(R.id.tvBmiCategory);
        Button btnBack         = findViewById(R.id.btnBack);
        Button btnDetail       = findViewById(R.id.btnDetail);

        tvBmiValue.setText(String.format("BMI: %.2f", bmi.getValue()));
        tvBmiCategory.setText(getString(R.string.result_category_prefix) + category.getFullName(this));

        btnBack.setOnClickListener(v -> finish());

        btnDetail.setOnClickListener(v -> {
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra(DetailActivity.EXTRA_GENERAL,  getString(category.generalRes));
            intent.putExtra(DetailActivity.EXTRA_SPECIFIC, category.specificRes != 0 ? getString(category.specificRes) : "");
            intent.putExtra(DetailActivity.EXTRA_MIN,      category.min);
            intent.putExtra(DetailActivity.EXTRA_MAX,      category.max);
            startActivity(intent);
        });
    }
}
