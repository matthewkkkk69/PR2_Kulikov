package ru.mirea.kulikov.pr2.printing;

public class Shop implements Printable {
    private final String name;

    public Shop(String name) {
        this.name = name;
    }

    @Override
    public void print() {
        System.out.println("Книжный магазин «" + name + "»");
    }
}
