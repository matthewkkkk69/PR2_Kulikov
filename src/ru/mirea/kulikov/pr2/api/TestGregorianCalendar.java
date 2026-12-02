package ru.mirea.kulikov.pr2.api;

import java.util.GregorianCalendar;

public class TestGregorianCalendar {
    public static void main(String[] args) {
        GregorianCalendar calendar = new GregorianCalendar();
        printDate("Текущая дата", calendar);
        calendar.setTimeInMillis(1_234_567_898_765L);
        printDate("Дата для 1234567898765 мс", calendar);
    }

    private static void printDate(String label, GregorianCalendar calendar) {
        System.out.printf("%s: %04d-%02d-%02d%n", label,
                calendar.get(GregorianCalendar.YEAR),
                calendar.get(GregorianCalendar.MONTH) + 1,
                calendar.get(GregorianCalendar.DAY_OF_MONTH));
    }
}
