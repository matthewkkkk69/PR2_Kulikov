package ru.mirea.kulikov.pr2.printing;

public class Book implements Printable {
    private final String name;
    private final String author;
    private final int year;

    public Book(String name, String author, int year) {
        this.name = name;
        this.author = author;
        this.year = year;
    }

    @Override
    public void print() {
        System.out.printf("Книга «%s», %s, %d%n", name, author, year);
    }

    public static void printBooks(Printable[] printable) {
        for (Printable publication : printable) {
            if (publication instanceof Book book) {
                System.out.println(book.name);
            }
        }
    }
}
