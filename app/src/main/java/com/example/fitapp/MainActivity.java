package com.example.fitapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import com.example.fitapp.calculator.EntryActivity;

public class MainActivity extends BaseActivity {

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_home;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnCalculate = findViewById(R.id.btnCalculate);
        btnCalculate.setOnClickListener(v ->
                startActivity(new Intent(this, EntryActivity.class))
        );
    }
}
