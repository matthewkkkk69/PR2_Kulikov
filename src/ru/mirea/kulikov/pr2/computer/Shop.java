package ru.mirea.kulikov.pr2.computer;

import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class Shop {
    private Computer[] computers = new Computer[0];

    public void add(Computer computer) {
        computers = Arrays.copyOf(computers, computers.length + 1);
        computers[computers.length - 1] = computer;
    }

    public Computer remove(int index) {
        Computer removed = computers[index];
        System.arraycopy(computers, index + 1, computers, index, computers.length - index - 1);
        computers = Arrays.copyOf(computers, computers.length - 1);
        return removed;
    }

    public List<Computer> getComputers() {
        return List.of(computers);
    }

    public List<Computer> find(String query) {
        String search = query.strip().toLowerCase(Locale.ROOT);
        return Arrays.stream(computers)
                .filter(computer -> (computer.brand() + " " + computer.model())
                        .toLowerCase(Locale.ROOT).contains(search))
                .toList();
    }
}
