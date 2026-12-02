package ru.mirea.kulikov.pr2.dates;

import java.time.LocalDate;
import java.time.format.FormatStyle;

public class TestStudent {
    public static void main(String[] args) {
        Student student = new Student("Иван Иванов", LocalDate.of(2006, 9, 15));
        System.out.println("По умолчанию: " + student);
        System.out.println("Короткий: " + student.toString(FormatStyle.SHORT));
        System.out.println("Средний: " + student.toString(FormatStyle.MEDIUM));
        System.out.println("Полный: " + student.toString(FormatStyle.FULL));
    }
}
