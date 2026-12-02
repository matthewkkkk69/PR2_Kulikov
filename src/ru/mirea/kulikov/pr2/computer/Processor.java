package ru.mirea.kulikov.pr2.computer;

public record Processor(String model, int cores) {
    public Processor {
        if (model == null || model.isBlank() || cores <= 0) {
            throw new IllegalArgumentException("Некорректные характеристики компонента.");
        }
    }
}
