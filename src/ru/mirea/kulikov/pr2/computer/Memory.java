package ru.mirea.kulikov.pr2.computer;

public record Memory(int gigabytes) {
    public Memory {
        if (gigabytes <= 0) {
            throw new IllegalArgumentException("Некорректные характеристики компонента.");
        }
    }
}
