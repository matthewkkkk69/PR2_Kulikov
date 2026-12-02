package ru.mirea.kulikov.pr2.printing;

public class TestPrintable {
    public static void main(String[] args) {
        Printable[] publications = {
            new Book("Отцы и дети", "И. С. Тургенев", 1862),
            new Magazine("Наука и жизнь"),
            new Book("Капитанская дочка", "А. С. Пушкин", 1836),
            new Magazine("Вокруг света")
        };
        for (Printable publication : publications) {
            publication.print();
        }
        new Shop("Читай-город").print();

        System.out.println("Только журналы:");
        Magazine.printMagazines(publications);
        System.out.println("Только книги:");
        Book.printBooks(publications);
    }
}
