package ru.mirea.kulikov.pr2.printing;

public class Magazine implements Printable {
    private final String name;

    public Magazine(String name) {
        this.name = name;
    }

    @Override
    public void print() {
        System.out.println("Журнал «" + name + "»");
    }

    public static void printMagazines(Printable[] printable) {
        for (Printable publication : printable) {
            if (publication instanceof Magazine magazine) {
                System.out.println(magazine.name);
            }
        }
    }
}
