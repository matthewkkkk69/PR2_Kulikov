package ru.mirea.kulikov.pr2.dates;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Student {
    private final String name;
    private final LocalDate birthDate;

    public Student(String name, LocalDate birthDate) {
        this.name = name;
        this.birthDate = birthDate;
    }

    public String formatBirthDate(FormatStyle style) {
        DateTimeFormatter formatter = DateTimeFormatter.ofLocalizedDate(style)
                .withLocale(Locale.forLanguageTag("ru-RU"));
        return birthDate.format(formatter);
    }

    public String toString(FormatStyle style) {
        return name + ", дата рождения " + formatBirthDate(style);
    }

    @Override
    public String toString() {
        return toString(FormatStyle.MEDIUM);
    }
}
