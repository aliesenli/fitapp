package com.example.fitapp.util;

public class BMI {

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

    public String getCategory() {
        double bmi = getValue();
        if (bmi < 18.5) return "Untergewicht";
        if (bmi < 25.0) return "Normalgewicht";
        if (bmi < 30.0) return "Übergewicht";
        return "Adipositas";
    }
}
