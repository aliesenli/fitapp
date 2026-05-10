package com.example.fitapp;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fitapp.calculator.EntryActivity;
import com.example.fitapp.config.SettingsActivity;
import com.example.fitapp.history.OverviewActivity;
import com.example.fitapp.rating.LegendActivity;

public abstract class BaseActivity extends AppCompatActivity {

    protected abstract int getSelfMenuItemId();

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        int selfId = getSelfMenuItemId();
        if (selfId != 0) {
            MenuItem self = menu.findItem(selfId);
            if (self != null) self.setVisible(false);
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_home) {
            startActivity(new Intent(this, MainActivity.class));
            return true;
        } else if (id == R.id.menu_calculator) {
            startActivity(new Intent(this, EntryActivity.class));
            return true;
        } else if (id == R.id.menu_rating) {
            startActivity(new Intent(this, LegendActivity.class));
            return true;
        } else if (id == R.id.menu_history) {
            startActivity(new Intent(this, OverviewActivity.class));
            return true;
        } else if (id == R.id.menu_settings) {
            startActivity(new Intent(this, SettingsActivity.class));
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}
