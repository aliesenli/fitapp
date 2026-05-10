package com.example.fitapp.history;

import android.os.Bundle;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;

public class OverviewActivity extends BaseActivity {

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_history;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_overview);
    }
}
