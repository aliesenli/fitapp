package com.example.fitapp.rating;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;
import com.example.fitapp.util.BMI;

import java.util.ArrayList;
import java.util.List;

public class LegendActivity extends BaseActivity {

    @Override
    protected int getSelfMenuItemId() {
        return R.id.menu_rating;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_legend);

        List<String> names = new ArrayList<>();
        for (BMI.Category cat : BMI.CATEGORIES) {
            names.add(cat.getFullName(this));
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_list_item_1, names);

        ListView listView = findViewById(R.id.lvCategories);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            BMI.Category cat = BMI.CATEGORIES.get(position);
            Intent intent = new Intent(this, DetailActivity.class);
            intent.putExtra(DetailActivity.EXTRA_GENERAL,  getString(cat.generalRes));
            intent.putExtra(DetailActivity.EXTRA_SPECIFIC, cat.specificRes != 0 ? getString(cat.specificRes) : "");
            intent.putExtra(DetailActivity.EXTRA_MIN,      cat.min);
            intent.putExtra(DetailActivity.EXTRA_MAX,      cat.max);
            startActivity(intent);
        });
    }
}
