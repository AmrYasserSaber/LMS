package com.library.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateUtils {
    private static final DateTimeFormatter UI_DATE = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private DateUtils() {}

    public static LocalDate addDays(LocalDate date, int days) {
        return date.plusDays(days);
    }

    public static String format(LocalDate date) {
        return date == null ? "" : UI_DATE.format(date);
    }
}
