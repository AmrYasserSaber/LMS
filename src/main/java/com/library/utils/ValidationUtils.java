package com.library.utils;

public class ValidationUtils {
    private ValidationUtils() {}

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    public static boolean isValidIsbn(String isbn) {
        if (isBlank(isbn)) return false;
        return isbn.replace("-", "").matches("^\\d{10}(\\d{3})?$");
    }
}
