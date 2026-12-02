package ru.mirea.kulikov.pr2.contracts;

public class TestContracts {
    public static void main(String[] args) {
        Nameable[] namedObjects = {new Planet("Земля"), new Car("Лада", 1_200_000)};
        for (Nameable object : namedObjects) {
            System.out.println("Имя: " + object.getName());
        }

        Priceable[] goods = {new Car("Лада", 1_200_000), new Ticket(750)};
        for (Priceable object : goods) {
            System.out.printf("Цена: %.2f руб.%n", object.getPrice());
        }
    }

    private record Planet(String name) implements Nameable {
        @Override public String getName() { return name; }
    }

    private record Car(String name, double price) implements Nameable, Priceable {
        @Override public String getName() { return name; }
        @Override public double getPrice() { return price; }
    }

    private record Ticket(double price) implements Priceable {
        @Override public double getPrice() { return price; }
    }
}
