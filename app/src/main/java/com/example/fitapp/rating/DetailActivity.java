package com.example.fitapp.rating;

import android.os.Bundle;
import android.widget.TextView;

import com.example.fitapp.BaseActivity;
import com.example.fitapp.R;

public class DetailActivity extends BaseActivity {

    public static final String EXTRA_GENERAL  = "extra_general";
    public static final String EXTRA_SPECIFIC = "extra_specific";
    public static final String EXTRA_MIN      = "extra_min";
    public static final String EXTRA_MAX      = "extra_max";

    @Override
    protected int getSelfMenuItemId() {
        return 0;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        String general  = getIntent().getStringExtra(EXTRA_GENERAL);
        String specific = getIntent().getStringExtra(EXTRA_SPECIFIC);
        double min      = getIntent().getDoubleExtra(EXTRA_MIN, 0);
        double max      = getIntent().getDoubleExtra(EXTRA_MAX, Double.MAX_VALUE);

        TextView tvGeneral  = findViewById(R.id.tvGeneral);
        TextView tvSpecific = findViewById(R.id.tvSpecific);
        TextView tvMin      = findViewById(R.id.tvMin);
        TextView tvMax      = findViewById(R.id.tvMax);

        tvGeneral.setText(general);
        tvSpecific.setText((specific != null && !specific.isEmpty()) ? specific : "–");
        tvMin.setText(min == 0.0 ? "–" : String.format("%.1f", min));
        tvMax.setText(max == Double.MAX_VALUE ? "–" : String.format("%.1f", max));
    }
}
