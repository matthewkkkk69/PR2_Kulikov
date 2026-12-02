package ru.mirea.kulikov.pr2.computer;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class TestComputerShop {
    public static void main(String[] args) {
        Shop shop = new Shop();
        try (Scanner scanner = new Scanner(System.in)) {
            ConsoleComputerInput console = new ConsoleComputerInput(scanner);
            ComputerInput input = console;
            while (true) {
                try {
                    switch (console.read("1 — добавить, 2 — удалить, 3 — найти, 4 — показать всё, 0 — выход")) {
                        case "1" -> {
                            shop.add(input.readComputer());
                            System.out.println("Компьютер добавлен.");
                        }
                        case "2" -> System.out.println("Удалён: " + shop.remove(
                                Integer.parseInt(console.read("Номер компьютера из списка")) - 1));
                        case "3" -> print(shop.find(console.read("Марка или модель")), false);
                        case "4" -> print(shop.getComputers(), true);
                        case "0" -> { return; }
                        default -> System.out.println("Выберите пункт от 0 до 4.");
                    }
                } catch (IllegalArgumentException | IndexOutOfBoundsException exception) {
                    System.out.println("Ошибка ввода: " + exception.getMessage());
                } catch (NoSuchElementException exception) {
                    return;
                }
            }
        }
    }

    private static void print(List<Computer> computers, boolean numbered) {
        if (computers.isEmpty()) {
            System.out.println("Компьютеры не найдены.");
        }
        for (int index = 0; index < computers.size(); index++) {
            String prefix = numbered ? (index + 1) + ". " : "";
            System.out.println(prefix + computers.get(index));
        }
    }
}
