package main;

public class BloodPressureCalculate {
    public String bloodPressureCategory(int systolic, int diastolic) {
        if (systolic >= 140 || diastolic >= 90) {
            return "HIGH";
        } else if (systolic >= 120 || diastolic >= 80) {
            return "AT_RISK";
        } else if (systolic < 90 || diastolic < 60) {
            return "LOW";
        } else {
            return "NORMAL";
        }
    }

    public String isInValidBloodPressure(int systolic, int diastolic) {
        if (systolic > 250 && diastolic > 150) {
            return "INVALID";
        } else {
            return "VALID";
        }
    }
}
