package com.example.fitapp.util;

import android.content.Context;

import androidx.annotation.StringRes;

import com.example.fitapp.R;

import java.util.Arrays;
import java.util.List;

public class BMI {

    public static class Category {
        public final @StringRes int generalRes;
        public final @StringRes int specificRes;
        public final double min;
        public final double max;

        Category(@StringRes int generalRes, @StringRes int specificRes, double min, double max) {
            this.generalRes = generalRes;
            this.specificRes = specificRes;
            this.min = min;
            this.max = max;
        }

        public String getFullName(Context context) {
            String g = context.getString(generalRes);
            if (specificRes == 0) return g;
            return g + " – " + context.getString(specificRes);
        }
    }

    public static final List<Category> CATEGORIES = Arrays.asList(
        new Category(R.string.bmi_cat_underweight, R.string.bmi_sub_very_severe,       0.0,  15.0),
        new Category(R.string.bmi_cat_underweight, R.string.bmi_sub_severe,            15.0, 16.0),
        new Category(R.string.bmi_cat_underweight, R.string.bmi_sub_moderate,          16.0, 17.0),
        new Category(R.string.bmi_cat_underweight, R.string.bmi_sub_mild,              17.0, 18.5),
        new Category(R.string.bmi_cat_normal,      0,                                  18.5, 25.0),
        new Category(R.string.bmi_cat_overweight,  0,                                  25.0, 30.0),
        new Category(R.string.bmi_cat_obese,       R.string.bmi_sub_obese_moderate,    30.0, 35.0),
        new Category(R.string.bmi_cat_obese,       R.string.bmi_sub_obese_severe,      35.0, 40.0),
        new Category(R.string.bmi_cat_obese,       R.string.bmi_sub_obese_very_severe, 40.0, Double.MAX_VALUE)
    );

    private final double weightKg;
    private final double heightCm;

    public BMI(double weightKg, double heightCm) {
        this.weightKg = weightKg;
        this.heightCm = heightCm;
    }

    public double getValue() {
        double heightM = heightCm / 100.0;
        return weightKg / (heightM * heightM);
    }

    public Category getCategory() {
        double bmi = getValue();
        for (int i = 0; i < CATEGORIES.size() - 1; i++) {
            if (bmi < CATEGORIES.get(i).max) return CATEGORIES.get(i);
        }
        return CATEGORIES.get(CATEGORIES.size() - 1);
    }

    public String getCategoryName(Context context) {
        return getCategory().getFullName(context);
    }
}
