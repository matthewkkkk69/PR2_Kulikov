package ru.mirea.kulikov.pr2.dates;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Scanner;

final class DateInput {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.uuuu HH:mm")
            .withResolverStyle(ResolverStyle.STRICT);

    static LocalDateTime read(Scanner scanner, String title) {
        System.out.println(title + " (дд.мм.гггг чч:мм):");
        return LocalDateTime.parse(scanner.nextLine().strip(), FORMAT);
    }
}
