package com.example.fitapp.config;

import android.os.Bundle;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;

public class SettingsActivity extends BaseActivity {

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_settings;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);
    }
}
