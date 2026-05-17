package com.example.fitapp.config;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;

public class UsersActivity extends BaseActivity {

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_settings;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_users);

        Spinner spinnerUsers = findViewById(R.id.spinnerUsers);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_item, UserStore.logins);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerUsers.setAdapter(adapter);

        SharedPreferences prefs = getSharedPreferences(UserStore.PREF_FILE, MODE_PRIVATE);
        String currentUser = prefs.getString(UserStore.KEY_CURRENT_USER, UserStore.DEFAULT_USER);
        int currentIndex = UserStore.logins.indexOf(currentUser);
        if (currentIndex >= 0) {
            spinnerUsers.setSelection(currentIndex);
        }

        spinnerUsers.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = UserStore.logins.get(position);
                prefs.edit().putString(UserStore.KEY_CURRENT_USER, selected).apply();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }
}
