package ru.mirea.kulikov.pr2.dates;

import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Date;
import java.util.Scanner;

public class AssignmentDates {
    public static void main(String[] args) {
        Date submission = new Date();
        try (Scanner scanner = new Scanner(System.in)) {
            Date received = Date.from(DateInput.read(scanner, "Дата и время получения задания")
                    .atZone(ZoneId.systemDefault()).toInstant());
            SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss z");
            System.out.println("Разработчик: Куликов");
            System.out.println("Получение: " + format.format(received));
            System.out.println("Сдача (текущее системное время): " + format.format(submission));
        }
    }
}
