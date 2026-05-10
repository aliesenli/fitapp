package com.example.fitapp.util;

import java.util.Arrays;
import java.util.List;

public class BMI {

    public static class Category {
        public final String general;
        public final String specific;
        public final double min;
        public final double max;

        Category(String general, String specific, double min, double max) {
            this.general = general;
            this.specific = specific;
            this.min = min;
            this.max = max;
        }

        public String getFullName() {
            if (specific == null || specific.isEmpty()) return general;
            return general + " – " + specific;
        }
    }

    // All 9 BMI categories per spec (Tabelle 002, German)
    public static final List<Category> CATEGORIES = Arrays.asList(
        new Category("Untergewichtig", "Sehr stark",      0.0,  15.0),
        new Category("Untergewichtig", "Stark",           15.0, 16.0),
        new Category("Untergewichtig", "Mässig",          16.0, 17.0),
        new Category("Untergewichtig", "Leicht",          17.0, 18.5),
        new Category("Normalgewichtig", "",               18.5, 25.0),
        new Category("Übergewichtig",  "",                25.0, 30.0),
        new Category("Fettleibig",     "Mässig (Grad I)", 30.0, 35.0),
        new Category("Fettleibig",     "Stark (Grad II)", 35.0, 40.0),
        new Category("Fettleibig",     "Sehr stark (Grad III)", 40.0, Double.MAX_VALUE)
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

    public String getCategoryName() {
        return getCategory().getFullName();
    }
}
