package ru.mirea.kulikov.pr2.dates;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Scanner;

public class CompareDates {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            LocalDateTime entered = DateInput.read(scanner, "Дата и время для сравнения");
            LocalDateTime now = LocalDateTime.now().truncatedTo(ChronoUnit.MINUTES);
            System.out.println("Системная дата и время: " + now);
            int comparison = entered.compareTo(now);
            if (comparison < 0) {
                System.out.println("Введённая дата раньше системной.");
            } else if (comparison > 0) {
                System.out.println("Введённая дата позже системной.");
            } else {
                System.out.println("Дата и время совпадают с точностью до минуты.");
            }
        }
    }
}
