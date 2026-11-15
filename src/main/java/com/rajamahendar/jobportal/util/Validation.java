package com.rajamahendar.jobportal.util;

import java.util.regex.Pattern;

/** Small helpers for cleaning and checking form input. */
public final class Validation {

    private static final Pattern EMAIL = Pattern.compile("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$");

    private Validation() {
    }

    /** Null-safe trim: returns "" when the value is missing. */
    public static String clean(String value) {
        return value == null ? "" : value.trim();
    }

    public static boolean isEmail(String value) {
        return value.length() <= 150 && EMAIL.matcher(value).matches();
    }

    public static boolean lengthBetween(String value, int min, int max) {
        return value.length() >= min && value.length() <= max;
    }
}
