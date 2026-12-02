package ru.mirea.kulikov.pr2.api;

import java.util.Date;

public class TestDate {
    public static void main(String[] args) {
        Date date = new Date();
        for (long milliseconds = 10_000; milliseconds <= 100_000_000_000L; milliseconds *= 10) {
            date.setTime(milliseconds);
            System.out.printf("%12d мс → %s%n", milliseconds, date.toString());
        }
    }
}
