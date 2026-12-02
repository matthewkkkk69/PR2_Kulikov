package ru.mirea.kulikov.pr2.computer;

public record Monitor(double diagonal, String resolution) {
    public Monitor {
        if (!Double.isFinite(diagonal) || diagonal <= 0 || resolution == null || resolution.isBlank()) {
            throw new IllegalArgumentException("Некорректные характеристики компонента.");
        }
    }
}
