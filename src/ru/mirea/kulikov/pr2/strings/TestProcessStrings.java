package ru.mirea.kulikov.pr2.strings;

public class TestProcessStrings {
    public static void main(String[] args) {
        StringOperations operations = new ProcessStrings();
        String value = "Пример";
        System.out.println("Строка: " + value);
        System.out.println("Число символов: " + operations.countCharacters(value));
        System.out.println("Нечётные позиции: " + operations.oddCharacters(value));
        System.out.println("Обратная строка: " + operations.reverse(value));
    }
}
