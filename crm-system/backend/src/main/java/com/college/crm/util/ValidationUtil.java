package com.college.crm.util;

public final class ValidationUtil {

    private ValidationUtil() {
    }

    public static boolean blank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean email(String value) {
        return value != null && value.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static int positiveInt(String value) {
        int n = Integer.parseInt(value);
        if (n <= 0) {
            throw new IllegalArgumentException("Value must be positive.");
        }
        return n;
    }

    public static double nonNegativeMoney(String value) {
        double n = Double.parseDouble(value);
        if (n < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        return n;
    }
}
