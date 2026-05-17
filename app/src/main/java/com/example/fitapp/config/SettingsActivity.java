package com.example.fitapp.config;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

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

        Button btnUsers    = findViewById(R.id.btnUsers);
        Button btnNewLogin = findViewById(R.id.btnNewLogin);

        btnUsers.setOnClickListener(v ->
                startActivity(new Intent(this, UsersActivity.class))
        );

        btnNewLogin.setOnClickListener(v -> showNewLoginDialog());
    }

    private void showNewLoginDialog() {
        EditText input = new EditText(this);
        input.setHint(getString(R.string.settings_dialog_hint));

        new AlertDialog.Builder(this)
                .setTitle(getString(R.string.settings_dialog_title))
                .setView(input)
                .setPositiveButton(getString(R.string.settings_dialog_ok), (dialog, which) -> {
                    String login = input.getText().toString().trim();
                    if (login.isEmpty()) {
                        Toast.makeText(this, getString(R.string.settings_toast_empty_login), Toast.LENGTH_SHORT).show();
                        return;
                    }
                    UserStore.logins.add(login);
                    SharedPreferences prefs = getSharedPreferences(UserStore.PREF_FILE, MODE_PRIVATE);
                    prefs.edit().putString(UserStore.KEY_CURRENT_USER, login).apply();
                })
                .setNegativeButton(getString(R.string.settings_dialog_cancel), null)
                .show();
    }
}
